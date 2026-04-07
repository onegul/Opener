package co.gul.opener.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import co.gul.opener.core.database.model.MessageEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MessageDao {
    @Query("SELECT * FROM messages WHERE conversationId = :conversationId ORDER BY timestamp ASC")
    fun getMessages(conversationId: String): Flow<List<MessageEntity>>

    @Upsert
    suspend fun insertMessage(message: MessageEntity)

    @Query("UPDATE messages SET status = 'DELIVERED' WHERE id = :messageId")
    suspend fun markDelivered(messageId: String)

    @Query("SELECT * FROM messages WHERE conversationId = :conversationId")
    suspend fun getLastMessage(conversationId: String): MessageEntity?
}