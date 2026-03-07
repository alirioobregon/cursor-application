package com.example.myapplicationcursor.domain.usecase

import com.example.myapplicationcursor.domain.model.User
import com.example.myapplicationcursor.domain.repository.AuthRepository

class LoginUseCase(private val authRepository: AuthRepository) {
    suspend operator fun invoke(username: String, password: String): Result<User> {
        if (username.isBlank() || password.isBlank()) {
            return Result.failure(IllegalArgumentException("El usuario y la contraseña no pueden estar vacíos"))
        }
        return authRepository.login(username, password)
    }
}
