package com.ms.datastorepreferenceskit.domain.use_case

import com.ms.datastorepreferenceskit.domain.model.UserPreferences
import com.ms.datastorepreferenceskit.domain.repository.PreferencesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTokenUseCase @Inject constructor(
    private val repository: PreferencesRepository
) {
    operator fun invoke(): Flow<UserPreferences> {
        return repository.getPreferences()
    }
}
