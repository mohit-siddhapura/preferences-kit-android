package com.ms.datastorepreferenceskit.data.serializer

import android.util.Base64
import com.ms.datastorepreferenceskit.data.util.Crypto
import com.ms.datastorepreferenceskit.domain.model.Secret
import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

/**
 * Custom serializer for the [Secret] value class.
 * It handles transparent AES encryption and decryption using [Crypto].
 */
object SecretSerializer : KSerializer<Secret> {
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor("Secret", PrimitiveKind.STRING)

    override fun serialize(encoder: Encoder, value: Secret) {
        try {
            val encryptedBytes = Crypto.encrypt(value.value.toByteArray())
            val base64 = Base64.encodeToString(encryptedBytes, Base64.DEFAULT)
            encoder.encodeString(base64)
        } catch (e: Exception) {
            encoder.encodeString(value.value) // Fallback to plain text if encryption fails
        }
    }

    override fun deserialize(decoder: Decoder): Secret {
        val base64Value = decoder.decodeString()
        if (base64Value.isEmpty()) return Secret("")
        
        return try {
            val encryptedBytes = Base64.decode(base64Value, Base64.DEFAULT)
            val decryptedValue = Crypto.decrypt(encryptedBytes).decodeToString()
            Secret(decryptedValue)
        } catch (e: Exception) {
            Secret(base64Value) // Fallback if it's already plain text
        }
    }
}
