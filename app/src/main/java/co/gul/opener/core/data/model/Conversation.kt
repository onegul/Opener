package co.gul.opener.core.data.model

/**
 * Represents a conversation thread with a peer.
 */
data class Conversation(
    val id: String,
    val peerId: String,
    val peerName: String,
    val peerBio: String,
    val peerAvatarColor: Int,
    val lastMessage: String?,
    val lastMessageTime: Long?,
    val unreadCount: Int = 0
)