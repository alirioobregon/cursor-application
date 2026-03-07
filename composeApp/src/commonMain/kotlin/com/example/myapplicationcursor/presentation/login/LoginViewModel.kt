package com.example.myapplicationcursor.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplicationcursor.domain.usecase.LoginUseCase
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class LoginViewModel(private val loginUseCase: LoginUseCase) : ViewModel() {

    // Observable UI state
    private val _state = MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state.asStateFlow()

    // Channel for one-time effects (not re-emitted on recomposition)
    private val _effect = Channel<LoginEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    // ─── Single entry point ───────────────────────────────────────────────────
    // The screen only calls this function. Each Intent maps to one action.
    fun onIntent(intent: LoginIntent) {
        when (intent) {
            is LoginIntent.UsernameChanged -> reduce { copy(username = intent.value, error = null) }
            is LoginIntent.PasswordChanged -> reduce { copy(password = intent.value, error = null) }
            is LoginIntent.LoginClicked    -> login()
        }
    }

    // ─── Private logic ────────────────────────────────────────────────────────
    private fun login() {
        val current = _state.value
        viewModelScope.launch {
            reduce { copy(isLoading = true, error = null) }

            loginUseCase(current.username, current.password)
                .onSuccess {
                    reduce { copy(isLoading = false) }
                    _effect.send(LoginEffect.NavigateToMain)
                }
                .onFailure { e ->
                    reduce { copy(isLoading = false, error = e.message) }
                }
        }
    }

    // ─── Reducer ──────────────────────────────────────────────────────────────
    // Helper that updates the state immutably.
    private fun reduce(block: LoginState.() -> LoginState) {
        _state.value = _state.value.block()
    }
}
