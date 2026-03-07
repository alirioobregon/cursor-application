package com.example.myapplicationcursor.presentation.login

/**
 * MVI Contract for the Login feature.
 *
 * Everything the login screen needs lives here:
 *  - State  → what the UI renders at any given moment
 *  - Intent → what the user can do
 *  - Effect → one-time events (navigate, show snackbar, etc.)
 */

// ─── State ────────────────────────────────────────────────────────────────────
// Full snapshot of the UI. The screen only needs this object to render itself.
data class LoginState(
    val username: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)

// ─── Intent ───────────────────────────────────────────────────────────────────
// Every action the user can fire from the screen.
sealed interface LoginIntent {
    data class UsernameChanged(val value: String) : LoginIntent
    data class PasswordChanged(val value: String) : LoginIntent
    data object LoginClicked : LoginIntent
}

// ─── Effect ───────────────────────────────────────────────────────────────────
// One-time events that are not part of the visual state.
// Example: navigating to another screen is not a persistent "state".
sealed interface LoginEffect {
    data object NavigateToMain : LoginEffect
}
