package com.ms.datastorepreferenceskit.domain.model

import com.ms.datastorepreferenceskit.data.serializer.SecretSerializer
import kotlinx.serialization.Serializable

/**
 * A value class that represents sensitive data.
 * When used in a [Serializable] class, it will be automatically encrypted/decrypted
 * by the [SecretSerializer].
 */
@Serializable(with = SecretSerializer::class)
@JvmInline
value class Secret(val value: String) {
    override fun toString(): String = "********"
}
