package co.gul.opener.core.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "known_peers")
data class KnownPeerEntity(
    @PrimaryKey val id: String,
    val name: String,
    val bio: String,
    val avatarColor: Int,
    val fcmToken: String?,
    val lastSeenAt: Long
)
