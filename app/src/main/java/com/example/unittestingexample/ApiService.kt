package com.example.unittestingexample

interface ApiService {
    suspend fun login(username: String, password: String): LoginResponse
}
