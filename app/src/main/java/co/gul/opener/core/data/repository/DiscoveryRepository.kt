package co.gul.opener.core.data.repository

import co.gul.opener.core.data.model.Message
import co.gul.opener.core.data.model.NearbyPeer
import kotlinx.coroutines.flow.Flow

interface DiscoveryRepository {
    val discoveredPeers: Flow<List<NearbyPeer>>

    suspend fun startDiscovery()

    suspend fun stopDiscovery()

    suspend fun sendMessage(peerId: String, message: Message): Boolean

    suspend fun sendWakeUpPing(peerId: String, peerFcmToken: String): Boolean
}