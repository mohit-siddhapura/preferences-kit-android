package com.ms.datastorepreferenceskit.presentation.main

class MainContract {
    data class State(
        val token: String = "",
        val isLoading: Boolean = false
    )

    sealed class Intent {
        data class EncryptToken(val token: String) : Intent()
        object DecryptToken : Intent()
        object Logout : Intent()
    }

    sealed class Effect {
        data class ShowError(val message: String) : Effect()
    }
}
