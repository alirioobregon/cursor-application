package com.example.myapplicationcursor.data.repository

import com.example.myapplicationcursor.domain.model.User
import com.example.myapplicationcursor.domain.repository.AuthRepository

class AuthRepositoryImpl : AuthRepository {

    override suspend fun login(username: String, password: String): Result<User> {
        // Simulated authentication — replace with real data source later
        return if (username == "usuario" && password == "1234") {
            Result.success(User(id = "1", username = username))
        } else {
            Result.failure(Exception("Usuario o contraseña incorrectos"))
        }
    }

    override suspend fun logout() {
        // Clear session / tokens
    }
}
