package co.gul.opener.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import co.gul.opener.core.database.model.KnownPeerEntity

@Dao
interface KnownPeerDao {
    @Upsert
    suspend fun upsert(peer: KnownPeerEntity)

    @Query("SELECT * FROM known_peers WHERE id = :id")
    suspend fun getPeer(id: String): KnownPeerEntity?

    @Query("SELECT * FROM known_peers ORDER BY lastSeenAt DESC")
    suspend fun getAllPeers(): List<KnownPeerEntity>

    @Query("UPDATE known_peers SET fcmToken = :token WHERE id = :peerId")
    suspend fun updateFcmToken(peerId: String, token: String)
}