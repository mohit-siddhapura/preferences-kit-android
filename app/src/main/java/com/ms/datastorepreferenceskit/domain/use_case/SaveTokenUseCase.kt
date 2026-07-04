package com.ms.datastorepreferenceskit.domain.use_case

import com.ms.datastorepreferenceskit.domain.model.Secret
import com.ms.datastorepreferenceskit.domain.repository.PreferencesRepository
import javax.inject.Inject

class SaveTokenUseCase @Inject constructor(
    private val repository: PreferencesRepository
) {
    suspend operator fun invoke(token: String, secretKey: String, password: String, userId: String, theme: Int) {
        repository.updatePreferences { 
            it.copy(
                token = Secret(token),
                secretKey = Secret(secretKey),
                password = Secret(password),
                userId = userId,
                appTheme = theme
            )
        }
    }
}
