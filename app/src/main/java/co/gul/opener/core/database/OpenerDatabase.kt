package co.gul.opener.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import co.gul.opener.core.database.dao.ConversationDao
import co.gul.opener.core.database.dao.KnownPeerDao
import co.gul.opener.core.database.dao.MessageDao
import co.gul.opener.core.database.model.ConversationEntity
import co.gul.opener.core.database.model.KnownPeerEntity
import co.gul.opener.core.database.model.MessageEntity

@Database(
    entities = [
        MessageEntity::class,
        ConversationEntity::class,
        KnownPeerEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class OpenerDatabase : RoomDatabase() {
    abstract fun messageDao(): MessageDao

    abstract fun conversationDao(): ConversationDao

    abstract fun knownPeerDao(): KnownPeerDao
}