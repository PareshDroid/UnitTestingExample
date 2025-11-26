package com.example.unittestingexample

class FakeApi : ApiService {
    override suspend fun login(username: String, password: String): LoginResponse {
        return LoginResponse(token = "fake_token_for_$username", userId = "user_$username")
    }
}