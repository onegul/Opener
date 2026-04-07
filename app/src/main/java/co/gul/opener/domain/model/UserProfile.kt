package co.gul.opener.domain.model

data class UserProfile(
    val id: String,
    val name: String,
    val bio: String,
    val avatarColor: Int = 0
)
