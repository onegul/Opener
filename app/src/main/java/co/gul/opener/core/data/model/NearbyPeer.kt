package co.gul.opener.core.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Represents a discovered nearby peer.
 */
@Parcelize
data class NearbyPeer(
    val id: String,
    val name: String,
    val bio: String,
    val connectionType: ConnectionType,
    val rssi: Int = 0,
    val isOnline: Boolean = true,
    val avatarColor: Int = 0
) : Parcelable

enum class ConnectionType {
    BLUETOOTH,
    WIFI_DIRECT,
    WIFI_AWARE,
    NAN
}