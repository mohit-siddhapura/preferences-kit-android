package com.ms.datastorepreferenceskit.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ms.datastorepreferenceskit.domain.use_case.GetTokenUseCase
import com.ms.datastorepreferenceskit.domain.use_case.LogoutUseCase
import com.ms.datastorepreferenceskit.domain.use_case.SaveTokenUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val saveTokenUseCase: SaveTokenUseCase,
    private val getTokenUseCase: GetTokenUseCase,
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(MainContract.State())
    val state: StateFlow<MainContract.State> = _state.asStateFlow()

    private val _effect = Channel<MainContract.Effect>()
    val effect = _effect.receiveAsFlow()

    fun handleIntent(intent: MainContract.Intent) {
        when (intent) {
            is MainContract.Intent.EncryptToken -> encryptToken(intent.token)
            is MainContract.Intent.DecryptToken -> decryptToken()
            is MainContract.Intent.Logout -> logout()
        }
    }

    private fun encryptToken(token: String) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                // Demonstrating saving multiple fields
                saveTokenUseCase(
                    token = token,
                    secretKey = "SECRET_KEY_123",
                    password = "PASSWORD",
                    userId = "Mohit",
                    theme = 1
                )
            } catch (e: Exception) {
                _effect.send(MainContract.Effect.ShowError(e.message ?: "Unknown Error"))
            } finally {
                _state.update { it.copy(isLoading = false) }
            }
        }
    }

    private fun decryptToken() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                val preferences = getTokenUseCase().first()
                // Showing combined info for demo
                val info = buildString {
                    append("Token: ${preferences.token?.value}\n")
                    append("Secret 1: ${preferences.secretKey?.value}\n")
                    append("Password: ${preferences.password?.value}\n")
                    append("User ID: ${preferences.userId}\n")
                    append("Theme: ${preferences.appTheme}")
                }
                _state.update { it.copy(token = info) }
            } catch (e: Exception) {
                _effect.send(MainContract.Effect.ShowError(e.message ?: "Unknown Error"))
            } finally {
                _state.update { it.copy(isLoading = false) }
            }
        }
    }

    private fun logout() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                // By default keepTheme = true
                logoutUseCase(keepTheme = true)
                _state.update { it.copy(token = "Logged out (Theme preserved)") }
            } catch (e: Exception) {
                _effect.send(MainContract.Effect.ShowError(e.message ?: "Logout Failed"))
            } finally {
                _state.update { it.copy(isLoading = false) }
            }
        }
    }
}
