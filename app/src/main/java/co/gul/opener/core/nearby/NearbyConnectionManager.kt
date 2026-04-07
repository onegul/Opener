package co.gul.opener.core.nearby

import android.Manifest
import android.annotation.SuppressLint
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothManager
import android.bluetooth.le.AdvertiseCallback
import android.bluetooth.le.AdvertiseData
import android.bluetooth.le.AdvertiseSettings
import android.bluetooth.le.BluetoothLeAdvertiser
import android.bluetooth.le.BluetoothLeScanner
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanFilter
import android.bluetooth.le.ScanResult
import android.bluetooth.le.ScanSettings
import android.content.Context
import android.content.pm.PackageManager
import android.net.wifi.WifiManager
import android.os.Build
import android.os.ParcelUuid
import android.util.Log
import androidx.core.content.ContextCompat
import co.gul.opener.core.model.ConnectionType
import co.gul.opener.core.model.NearbyPeer
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Opener's service UUID - all devices advertising this UUID are Opener peers.
 * The 16-byte payload encodes the user's ID + name for discovery.
 */
val OPENER_SERVICE_UUID: UUID = UUID.fromString("0000FEED-0000-1000-8000-00805F9B34FB")

@Singleton
@SuppressLint("MissingPermission")
class NearbyConnectionManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val bluetoothManager =
        context.getSystemService(Context.BLUETOOTH_SERVICE) as? BluetoothManager
    private val bluetoothAdapter: BluetoothAdapter? = bluetoothManager?.adapter

    private val wifiManager =
        context.applicationContext.getSystemService(Context.WIFI_SERVICE) as? WifiManager

    private val _discoveredPeers = MutableStateFlow<List<NearbyPeer>>(emptyList())
    val discoveredPeers = _discoveredPeers.asStateFlow()

    private var leScanner: BluetoothLeScanner? = null
    private var leAdvertiser: BluetoothLeAdvertiser? = null
    private var scanCallback: ScanCallback? = null
    private var advertiseCallback: AdvertiseCallback? = null

    // In-memory map of currently visible peers
    private val peerMap = mutableMapOf<String, NearbyPeer>()

    // --- BLE Advertising ------------------------------------------

    fun startBleAdvertising(userId: String, userName: String) {
        if (!hasBlePermissions()) {
            Log.w(TAG, "Missing BLE permissions, skipping advertising")
            return
        }
        val adapter = bluetoothAdapter ?: run {
            Log.w(TAG, "Bluetooth not available")
            return
        }
        if (!adapter.isEnabled) {
            Log.w(TAG, "Bluetooth disabled")
            return
        }

        leAdvertiser = adapter.bluetoothLeAdvertiser ?: run {
            Log.w(TAG, "BLE advertising not supported")
            return
        }

        val settings = AdvertiseSettings.Builder()
            .setAdvertiseMode(AdvertiseSettings.ADVERTISE_MODE_LOW_LATENCY)
            .setTxPowerLevel(AdvertiseSettings.ADVERTISE_TX_POWER_MEDIUM)
            .setConnectable(true)
            .setTimeout(0)
            .build()

        // Encode "id|name" into 20 bytes max
        val payload = "$userId|$userName".take(20).toByteArray()

        val data = AdvertiseData.Builder()
            .addServiceUuid(ParcelUuid(OPENER_SERVICE_UUID))
            .addServiceData(ParcelUuid(OPENER_SERVICE_UUID), payload)
            .setIncludeDeviceName(false)
            .build()

        advertiseCallback = object : AdvertiseCallback() {
            override fun onStartSuccess(settingsInEffect: AdvertiseSettings) {
                Log.d(TAG, "BLE advertising started")
            }

            override fun onStartFailure(errorCode: Int) {
                Log.e(TAG, "BLE advertising failed: $errorCode")
            }
        }

        runCatching {
            leAdvertiser?.startAdvertising(settings, data, advertiseCallback)
        }.onFailure { Log.e(TAG, "startAdvertising exception: ${it.message}") }
    }

    fun stopBleAdvertising() {
        runCatching {
            advertiseCallback?.let { leAdvertiser?.stopAdvertising(it) }
        }
        advertiseCallback = null
        leAdvertiser = null
    }

    // --- BLE Scanning ---------------------------------------------
    fun startBleScanning() {
        if (!hasBlePermissions()) return
        val adapter = bluetoothAdapter ?: return
        if (!adapter.isEnabled) return

        leScanner = adapter.bluetoothLeScanner ?: run {
            Log.w(TAG, "BLE scanner not available")
            return
        }

        val filter = ScanFilter.Builder()
            .setServiceUuid(ParcelUuid(OPENER_SERVICE_UUID))
            .build()

        val settings = ScanSettings.Builder()
            .setScanMode(ScanSettings.SCAN_MODE_LOW_LATENCY)
            .build()

        scanCallback = object : ScanCallback() {
            override fun onScanResult(callbackType: Int, result: ScanResult) {
                handleBleResult(result)
            }

            override fun onBatchScanResults(results: List<ScanResult>) {
                results.forEach { handleBleResult(it) }
            }

            override fun onScanFailed(errorCode: Int) {
                Log.e(TAG, "BLE scan failed: $errorCode")
            }
        }

        runCatching {
            leScanner?.startScan(listOf(filter), settings, scanCallback)
        }.onFailure { Log.e(TAG, "startScan exception: ${it.message}") }
    }

    fun stopBleScanning() {
        runCatching {
            scanCallback?.let { leScanner?.stopScan(it) }
        }
        scanCallback = null
        leScanner = null
    }

    private fun handleBleResult(result: ScanResult) {
        val serviceData = result.scanRecord
            ?.getServiceData(ParcelUuid(OPENER_SERVICE_UUID)) ?: return

        val payload = String(serviceData)
        val parts = payload.split("|", limit = 2)
        if (parts.size < 2) return

        val peerId = parts[0]
        val peerName = parts[1]

        val peer = NearbyPeer(
            id = peerId,
            name = peerName,
            bio = "",
            connectionType = ConnectionType.BLUETOOTH,
            rssi = result.rssi,
            isOnline = true,
            avatarColor = generateColor(peerId)
        )

        peerMap[peerId] = peer
        _discoveredPeers.value = peerMap.values.toList()
    }

    // --- Wi-Fi Hotspot naming ------------------------------------

    /**
     * Returns the SSID the OS will use when the user creates a hotspot, and provides guidance for
     * the desired "Join_Opener_to_Chat_with_<Name>" SSID.
     *
     * Note: On Android 10+ programmatic SSID customization requires TETHER_PRIVILEGE which is a
     * system/carrier permission.
     * Opener will guide the user via notification text instead.
     */
    fun buildHotspotSsidSuggestion(userName: String): String =
        "Join_Opener_to_Chat_with_${userName.replace(" ", "_")}"

    fun removePeer(peerId: String) {
        peerMap.remove(peerId)
        _discoveredPeers.value = peerMap.values.toList()
    }

    fun clearPeers() {
        peerMap.clear()
        _discoveredPeers.value = emptyList()
    }

    fun addIncomingPeer(peer: NearbyPeer) {
        peerMap[peer.id] = peer
        _discoveredPeers.value = peerMap.values.toList()
    }

    fun isBluetoothSupported(): Boolean = bluetoothAdapter != null

    fun isBluetoothEnabled(): Boolean = bluetoothAdapter?.isEnabled == true

    private fun hasBlePermissions(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S)
            hasPermission(Manifest.permission.BLUETOOTH_SCAN) &&
                    hasPermission(Manifest.permission.BLUETOOTH_CONNECT) &&
                    hasPermission(Manifest.permission.BLUETOOTH_ADVERTISE)
        else
            hasPermission(Manifest.permission.BLUETOOTH) &&
                    hasPermission(Manifest.permission.ACCESS_FINE_LOCATION)
    }

    private fun hasPermission(permission: String): Boolean =
        ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED

    private fun generateColor(seed: String): Int {
        val colors = listOf(
            0xFF1A73E8.toInt(),
            0xFF00BCD4.toInt(),
            0xFF4CAF50.toInt(),
            0xFFFF5722.toInt(),
            0xFF9C27B0.toInt(),
            0xFFFF9800.toInt(),
            0xFF795548.toInt(),
            0xFF607D8B.toInt()
        )
        return colors[seed.hashCode().and(0x7FFFFFFF) % colors.size]
    }

    companion object {
        private const val TAG = "NearbyConnectionManager"
    }
}