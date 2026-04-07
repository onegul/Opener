package co.gul.opener.core.data.model

import co.gul.opener.core.database.model.MessageEntity
import co.gul.opener.core.model.Message

fun Message.asEntity() = MessageEntity(
    id = id,
    conversationId = conversationId,
    senderId = senderId,
    text = text,
    timestamp = timestamp,
    isOutgoing = isOutgoing,
    status = status.name
)