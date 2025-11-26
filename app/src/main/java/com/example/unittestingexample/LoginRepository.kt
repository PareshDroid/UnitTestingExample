package com.example.unittestingexample

class LoginRepository(private val api: ApiService) {

    suspend fun login(username: String, password: String): Result<String> {
        return try {
            val response = api.login(username, password)
            Result.success(response.token)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
