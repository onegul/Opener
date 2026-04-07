package co.gul.opener.core.data.repository

import co.gul.opener.core.model.UserProfile
import co.gul.opener.core.datastore.OpenerUserProfileDataSource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocalProfileRepository @Inject constructor(
    private val profileDataSource: OpenerUserProfileDataSource
) : ProfileRepository {
    override val profile: Flow<UserProfile?>
        get() = TODO("Not yet implemented")

    override suspend fun saveProfile(profile: UserProfile) {
        TODO("Not yet implemented")
    }

    override suspend fun getProfile(): UserProfile? {
        TODO("Not yet implemented")
    }
}