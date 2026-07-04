package com.ms.datastorepreferenceskit.data.serializer

import androidx.datastore.core.Serializer
import com.ms.datastorepreferenceskit.domain.model.UserPreferences
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.io.InputStream
import java.io.OutputStream

object UserPreferencesSerializer : Serializer<UserPreferences> {
    override val defaultValue: UserPreferences = UserPreferences()

    override suspend fun readFrom(input: InputStream): UserPreferences {
        return try {
            val jsonString = input.readBytes().decodeToString()
            if (jsonString.isEmpty()) return defaultValue
            Json.decodeFromString(UserPreferences.serializer(), jsonString)
        } catch (e: Exception) {
            defaultValue
        }
    }

    override suspend fun writeTo(t: UserPreferences, output: OutputStream) {
        // The SecretSerializer handles encryption automatically for fields of type Secret
        val jsonString = Json.encodeToString(UserPreferences.serializer(), t)
        withContext(Dispatchers.IO) {
            output.write(jsonString.toByteArray())
        }
    }
}
