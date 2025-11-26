package com.example.unittestingexample


import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private lateinit var repository: LoginRepository
    private lateinit var viewModel: LoginViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Before
    fun setup() {
        repository = mock()
        viewModel = LoginViewModel(repository)
    }

    @Test
    fun `login success updates LiveData`() = runTest {
        // Arrange
        whenever(repository.login("paresh", "1234"))
            .thenReturn(Result.success("Token123"))

        // Act
        viewModel.login("paresh", "1234")
        testDispatcher.scheduler.advanceUntilIdle()
        // Assert
        val result = viewModel.loginState.getOrAwaitValue()
        assertEquals("Token123", result.getOrNull())
    }

    @Test
    fun `login failure updates LiveData`() = runTest {
        // Arrange
        val error = RuntimeException("Login failed")

        whenever(repository.login("paresh", "1111"))
            .thenReturn(Result.failure(error))

        // Act
        viewModel.login("paresh", "1111")
        testDispatcher.scheduler.advanceUntilIdle()
        // Assert
        val result = viewModel.loginState.getOrAwaitValue()
        assertTrue(result.isFailure)
    }
}
