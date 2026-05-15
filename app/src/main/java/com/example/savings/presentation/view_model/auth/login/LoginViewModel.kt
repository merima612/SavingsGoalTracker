package com.example.savings.presentation.view_model.auth.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.savings.presentation.view_model.auth.login.LoginUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Init)
    val uiState = _uiState.asStateFlow()
    var email by mutableStateOf("")
    var password by mutableStateOf("")
    val isLoginEnabled: Boolean
        get() = email.contains("@") && password.length >= 6

    fun onLoginClick() {
        viewModelScope.launch {
            _uiState.value = LoginUiState.Loading
            try {
                _uiState.value = LoginUiState.Success(isLoggedIn = true)
            } catch (e: Exception) {
                _uiState.value = LoginUiState.Error("Invalid credentials")
            }
        }
    }
}