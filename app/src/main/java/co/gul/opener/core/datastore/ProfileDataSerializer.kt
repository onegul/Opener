package co.gul.opener.core.datastore

import androidx.datastore.core.CorruptionException
import androidx.datastore.core.Serializer
import co.gul.opener.core.datastore.model.ProfileData
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import java.io.InputStream
import java.io.OutputStream

object ProfileDataSerializer : Serializer<ProfileData> {
    override val defaultValue: ProfileData = ProfileData(
        id = "user_id",
        name = "user_name",
        bio = "user_bio",
        avatarColor = 0
    )

    override suspend fun readFrom(input: InputStream): ProfileData =
        try {
            // readFrom is already called on the data store background thread
            Json.decodeFromString<ProfileData>(input.readBytes().decodeToString())
        } catch (exception: SerializationException) {
            throw CorruptionException("Unable to read User profile data", exception)
        }

    override suspend fun writeTo(t: ProfileData, output: OutputStream) {
        // writeTo is already called on the data store background thread
        output.write(Json.encodeToString(t).encodeToByteArray())
    }
}