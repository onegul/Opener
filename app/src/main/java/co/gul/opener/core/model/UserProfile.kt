package co.gul.opener.core.model

data class UserProfile(
    val id: String,
    val name: String,
    val bio: String,
    val avatarColor: Int = 0
)
