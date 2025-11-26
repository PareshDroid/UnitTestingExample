package com.example.unittestingexample

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val repository: LoginRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<Result<String>?>(null)
    val uiState: StateFlow<Result<String>?> = _uiState

    fun login(username: String, password: String) {
        viewModelScope.launch {
            val result = repository.login(username, password)
            _uiState.value = result
        }
    }
}
