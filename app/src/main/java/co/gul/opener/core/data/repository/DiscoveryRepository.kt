package co.gul.opener.core.data.repository

import co.gul.opener.core.model.Message
import co.gul.opener.core.model.NearbyPeer
import kotlinx.coroutines.flow.Flow

interface DiscoveryRepository {
    val discoveredPeers: Flow<List<NearbyPeer>>

    suspend fun startDiscovery()

    suspend fun stopDiscovery()

    suspend fun sendMessage(peerId: String, message: Message): Boolean

    suspend fun sendWakeUpPing(peerId: String, peerFcmToken: String): Boolean
}