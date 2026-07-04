package com.ms.datastorepreferenceskit.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class UserPreferences(
    // By using the Secret type, these are automatically encrypted/decrypted
    val token: Secret? = null,
    val secretKey: Secret? = null,
    val password: Secret? = null,

    // Non-sensitive fields (plain text)
    val userId: String? = null,
    val userName: String? = null,
    val appTheme: Int = 0
)
