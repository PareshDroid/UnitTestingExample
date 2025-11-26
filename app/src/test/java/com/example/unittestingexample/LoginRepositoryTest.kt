package com.example.unittestingexample

import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class LoginRepositoryTest {

    private lateinit var api: ApiService
    private lateinit var repository: LoginRepository

    @Before
    fun setup() {
        api = mock()
        repository = LoginRepository(api)
    }

    @Test
    fun `login success returns token`() = runTest {
        // Arrange
        whenever(api.login("paresh", "1234"))
            .thenReturn(LoginResponse("Token123", "User1"))

        // Act
        val result = repository.login("paresh", "1234")

        // Assert
        assertTrue(result.isSuccess)
        assertEquals("Token123", result.getOrNull())
    }

    @Test
    fun `login failure returns error`() = runTest {
        // Arrange
        whenever(api.login("paresh", "wrong"))
            .thenThrow(RuntimeException("Invalid credentials"))

        // Act
        val result = repository.login("paresh", "wrong")

        // Assert
        assertTrue(result.isFailure)
    }
}
