package com.ms.datastorepreferenceskit.data.repository

import androidx.datastore.core.DataStore
import com.ms.datastorepreferenceskit.domain.model.UserPreferences
import com.ms.datastorepreferenceskit.domain.repository.PreferencesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PreferencesRepositoryImpl @Inject constructor(
    private val dataStore: DataStore<UserPreferences>
) : PreferencesRepository {

    override fun getPreferences(): Flow<UserPreferences> {
        return dataStore.data
    }

    override suspend fun updatePreferences(update: (UserPreferences) -> UserPreferences) {
        dataStore.updateData { currentPrefs ->
            update(currentPrefs)
        }
    }

    override suspend fun clearSession() {
        dataStore.updateData { 
            UserPreferences() // Reset to default (all null/0)
        }
    }

    override suspend fun clearAllButTheme() {
        dataStore.updateData { current ->
            UserPreferences(appTheme = current.appTheme)
        }
    }
}
