package com.ms.datastorepreferenceskit.domain.use_case

import com.ms.datastorepreferenceskit.domain.repository.PreferencesRepository
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val repository: PreferencesRepository
) {
    suspend operator fun invoke(keepTheme: Boolean = true) {
        if (keepTheme) {
            repository.clearAllButTheme()
        } else {
            repository.clearSession()
        }
    }
}
