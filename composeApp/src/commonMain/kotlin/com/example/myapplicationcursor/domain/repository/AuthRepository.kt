package com.example.myapplicationcursor.domain.repository

import com.example.myapplicationcursor.domain.model.User

interface AuthRepository {
    suspend fun login(username: String, password: String): Result<User>
    suspend fun logout()
}
