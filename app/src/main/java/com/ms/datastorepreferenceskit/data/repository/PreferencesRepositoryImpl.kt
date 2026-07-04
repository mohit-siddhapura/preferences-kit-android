package com.ms.datastorepreferenceskit.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import com.ms.datastorepreferenceskit.data.serializer.UserPreferencesSerializer
import com.ms.datastorepreferenceskit.domain.model.UserPreferences
import com.ms.datastorepreferenceskit.domain.repository.PreferencesRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<UserPreferences> by dataStore(
    fileName = "user-preferences",
    serializer = UserPreferencesSerializer
)

@Singleton
class PreferencesRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : PreferencesRepository {

    override fun getPreferences(): Flow<UserPreferences> {
        return context.dataStore.data
    }

    override suspend fun updatePreferences(update: (UserPreferences) -> UserPreferences) {
        context.dataStore.updateData { currentPrefs ->
            update(currentPrefs)
        }
    }

    override suspend fun clearSession() {
        context.dataStore.updateData { 
            UserPreferences() // Reset to default (all null/0)
        }
    }

    override suspend fun clearAllButTheme() {
        context.dataStore.updateData { current ->
            UserPreferences(appTheme = current.appTheme)
        }
    }
}
