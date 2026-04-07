package co.gul.opener.core.datastore

import androidx.datastore.core.DataStore
import co.gul.opener.core.datastore.model.ProfileData
import javax.inject.Inject

class OpenerUserProfileDataSource @Inject constructor(
    private val userProfileDataStore: DataStore<ProfileData>
) {
    val userProfile = userProfileDataStore.data

    /**
     * Creates user, when user opens the app for the first time.
     */
    suspend fun createUser(userId: String) {
        userProfileDataStore.updateData {
            it.copy(
                id = userId,
                avatarColor = generateColor(userId)
            )
        }
    }

    suspend fun setUserName(name: String) {
        userProfileDataStore.updateData {
            it.copy(
                name = name
            )
        }
    }

    suspend fun setUserBio(bio: String) {
        userProfileDataStore.updateData {
            it.copy(
                bio = bio
            )
        }
    }

    suspend fun setUserAvatarColor(color: Int) {
        userProfileDataStore.updateData {
            it.copy(
                avatarColor = color
            )
        }
    }

    private fun generateColor(seed: String): Int {
        val colors = listOf(
            0xFF1A73E8.toInt(),
            0xFF00BCD4.toInt(),
            0xFF4CAF50.toInt(),
            0xFFFF5722.toInt(),
            0xFF9C27B0.toInt(),
            0xFFFF9800.toInt()
        )
        return colors[seed.hashCode().and(0x7FFFFFFF) % colors.size]
    }
}