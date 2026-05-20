package com.example.savings.presentation.view_model.auth.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.savings.model.repository.user.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Init)
    val uiState = _uiState.asStateFlow()

    var email by mutableStateOf("")
    var password by mutableStateOf("")

    val isLoginEnabled: Boolean
        get() = email.contains("@") && password.length >= 6

    fun onLoginClick() {
        if (!isLoginEnabled) return

        viewModelScope.launch {
            _uiState.value = LoginUiState.Loading
            try {
                val user = repository.getUserByEmailAndPassword(email, password)

                if (user != null) {
                    _uiState.value = LoginUiState.Success(isLoggedIn = true)
                } else {
                    _uiState.value = LoginUiState.Error("Invalid email or password")
                }
            } catch (e: Exception) {
                _uiState.value = LoginUiState.Error("Database error: ${e.message}")
            }
        }
    }
}