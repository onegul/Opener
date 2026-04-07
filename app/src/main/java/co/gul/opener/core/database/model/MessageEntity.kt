package co.gul.opener.core.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import co.gul.opener.core.model.Message
import co.gul.opener.core.model.MessageStatus

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey val id: String,
    val conversationId: String,
    val senderId: String,
    val text: String,
    val timestamp: Long,
    val isOutgoing: Boolean,
    val status: String = "SENT"
)

fun MessageEntity.asExternalModel() = Message(
    id = id,
    conversationId = conversationId,
    senderId = senderId,
    text = text,
    timestamp = timestamp,
    isOutgoing = isOutgoing,
    status = runCatching { MessageStatus.valueOf(status) }.getOrDefault(MessageStatus.SENT)
)