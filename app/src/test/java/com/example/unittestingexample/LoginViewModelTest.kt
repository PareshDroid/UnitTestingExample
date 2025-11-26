package com.example.unittestingexample

import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    private val repo = mock<LoginRepository>()
    private lateinit var viewModel: LoginViewModel

    private val testDispatcher = StandardTestDispatcher()


    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
    
    @Before
    fun setup() {
        viewModel = LoginViewModel(repo)
        Dispatchers.setMain(testDispatcher)
    }

    @Test
    fun `login success updates uiState`() = runTest {
        whenever(repo.login("paresh", "1234"))
            .thenReturn(Result.success("Token123"))

        viewModel.login("paresh", "1234")

        advanceUntilIdle() // run coroutine tasks

        val state = viewModel.uiState.value!!

        assertEquals("Token123", state.getOrNull())
    }

    @Test
    fun `login failure updates uiState`() = runTest {
        val error = RuntimeException("Failed")

        whenever(repo.login("paresh", "111"))
            .thenReturn(Result.failure(error))

        viewModel.login("paresh", "111")

        advanceUntilIdle()

        val state = viewModel.uiState.value!!

        assertTrue(state.isFailure)
    }
}
