package co.gul.opener.core.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import co.gul.opener.core.model.Conversation

@Entity(tableName = "conversations")
data class ConversationEntity(
    @PrimaryKey val id: String,
    val peerId: String,
    val peerName: String,
    val peerBio: String,
    val peerAvatarColor: Int,
    val lastMessage: String?,
    val lastMessageTime: Long?,
    val unreadCount: Int = 0
)

fun ConversationEntity.asExternalModel() = Conversation(
    id = id,
    peerId = peerId,
    peerName = peerName,
    peerBio = peerBio,
    peerAvatarColor = peerAvatarColor,
    lastMessage = lastMessage,
    lastMessageTime = lastMessageTime,
    unreadCount = unreadCount
)