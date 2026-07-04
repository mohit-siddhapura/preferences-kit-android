package com.ms.datastorepreferenceskit.domain.repository

import com.ms.datastorepreferenceskit.domain.model.UserPreferences
import kotlinx.coroutines.flow.Flow

interface PreferencesRepository {
    fun getPreferences(): Flow<UserPreferences>
    suspend fun updatePreferences(update: (UserPreferences) -> UserPreferences)
    suspend fun clearSession()
    suspend fun clearAllButTheme()
}
