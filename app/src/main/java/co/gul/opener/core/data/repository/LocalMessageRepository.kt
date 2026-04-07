package co.gul.opener.core.data.repository

import co.gul.opener.core.data.model.asEntity
import co.gul.opener.core.database.dao.ConversationDao
import co.gul.opener.core.database.dao.MessageDao
import co.gul.opener.core.database.model.ConversationEntity
import co.gul.opener.core.database.model.asExternalModel
import co.gul.opener.core.model.Conversation
import co.gul.opener.core.model.Message
import co.gul.opener.core.model.NearbyPeer
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocalMessageRepository @Inject constructor(
    private val messageDao: MessageDao,
    private val conversationDao: ConversationDao
) : MessageRepository {
    override fun getMessages(conversationId: String): Flow<List<Message>> =
        messageDao.getMessages(conversationId).map { list ->
            list.map { it.asExternalModel() }
        }

    override suspend fun insertMessage(message: Message) {
        messageDao.insertMessage(message.asEntity())
        conversationDao.updateLastMessage(
            message.conversationId,
            message.text,
            message.timestamp
        )
        if (!message.isOutgoing)
            conversationDao.incrementUnread(message.conversationId)
    }

    override suspend fun markDelivered(messageId: String) =
        messageDao.markDelivered(messageId)

    override suspend fun getConversations(): Flow<List<Conversation>> =
        conversationDao.getConversations().map { list ->
            list.map { it.asExternalModel() }
        }

    override suspend fun getOrCreateConversation(peer: NearbyPeer, myId: String): String {
        val existing = conversationDao.getConversationByPeerId(peer.id)
        if (existing != null) return existing.id
        val conversationId = UUID.nameUUIDFromBytes(
            "${minOf(myId, peer.id)}_${maxOf(myId, peer.id)}".toByteArray()
        ).toString()

        conversationDao.upsert(
            ConversationEntity(
                id = conversationId,
                peerId = peer.id,
                peerName = peer.name,
                peerBio = peer.bio,
                peerAvatarColor = peer.avatarColor,
                lastMessage = null,
                lastMessageTime = null
            )
        )
        return conversationId
    }
}