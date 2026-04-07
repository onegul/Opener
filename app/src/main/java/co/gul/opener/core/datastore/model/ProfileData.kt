package co.gul.opener.core.datastore.model

import kotlinx.serialization.Serializable

@Serializable
data class ProfileData(
    val id: String,
    val name: String,
    val bio: String,
    val avatarColor: Int
)
