package co.gul.opener.core.data.repository

import co.gul.opener.core.data.model.Conversation
import co.gul.opener.core.data.model.Message
import co.gul.opener.core.data.model.NearbyPeer
import kotlinx.coroutines.flow.Flow

interface MessageRepository {
    fun getMessages(conversationId: String): Flow<List<Message>>

    suspend fun insertMessage(message: Message)

    suspend fun markDelivered(messageId: String)

    suspend fun getConversations(): Flow<List<Conversation>>

    suspend fun getOrCreateConversation(peer: NearbyPeer, myId: String): String
}