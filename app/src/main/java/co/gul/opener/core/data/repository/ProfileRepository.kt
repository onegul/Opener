package co.gul.opener.core.data.repository

import co.gul.opener.core.data.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface ProfileRepository {
    val profile: Flow<UserProfile?>

    suspend fun saveProfile(profile: UserProfile)

    suspend fun getProfile(): UserProfile?
}