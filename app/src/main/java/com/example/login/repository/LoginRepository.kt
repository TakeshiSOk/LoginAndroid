package com.example.login.repository

import com.example.login.data.model.LoginRequest
import com.example.login.network.RetrofitInstance

class LoginRepository {
    suspend fun login(email: String, password: String): Result<String> {
        return try {
            val response = RetrofitInstance.api.login(LoginRequest(username = email, password = password))
            Result.success(response.accessToken)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}