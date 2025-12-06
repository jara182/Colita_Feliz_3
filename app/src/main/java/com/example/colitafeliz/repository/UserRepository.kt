package com.example.colitafeliz.repository

import kotlinx.coroutines.delay

class UserRepository {
    private val demoEmail = "demo@colita.cl"
    private val demoPass  = "123456"

    suspend fun login(email: String, pass: String): Result<Unit> {
        delay(400)
        return if (email == demoEmail && pass == demoPass)
            Result.success(Unit) else Result.failure(IllegalArgumentException("Credenciales inválidas"))
    }
}