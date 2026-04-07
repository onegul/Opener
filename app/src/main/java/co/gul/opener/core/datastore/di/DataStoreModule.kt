package co.gul.opener.core.datastore.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.DataStoreFactory
import androidx.datastore.dataStoreFile
import co.gul.opener.core.common.network.Dispatcher
import co.gul.opener.core.common.network.OpenerDispatchers.IO
import co.gul.opener.core.common.network.di.ApplicationScope
import co.gul.opener.core.datastore.ProfileDataSerializer
import co.gul.opener.core.datastore.model.ProfileData
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataStoreModule {
    @Provides
    @Singleton
    internal fun providesUserProfileDataStore(
        @ApplicationContext context: Context,
        @Dispatcher(IO) ioDispatcher: CoroutineDispatcher,
        @ApplicationScope scope: CoroutineScope,
        profileDataSerializer: ProfileDataSerializer
    ): DataStore<ProfileData> =
        DataStoreFactory.create(
            serializer = profileDataSerializer,
            scope = CoroutineScope(scope.coroutineContext + ioDispatcher)
        ) {
            context.dataStoreFile("profile_data.json")
        }
}