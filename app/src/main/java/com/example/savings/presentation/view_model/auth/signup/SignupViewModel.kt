package com.example.savings.presentation.view_model.auth.signup

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.savings.presentation.utils.AuthValidators
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignupViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow<RegistrationUiState>(RegistrationUiState.Init)
    val uiState = _uiState.asStateFlow()

    var email by mutableStateOf("")
    var password by mutableStateOf("")
    var confirmPassword by mutableStateOf("")

    val isFormValid: Boolean
        get() = AuthValidators.validateEmail(email) == null &&
                AuthValidators.validatePassword(password) == null &&
                AuthValidators.validateConfirmPassword(password, confirmPassword) == null

    fun onSignupClick() {
        viewModelScope.launch {
            _uiState.value = RegistrationUiState.Loading
            try {
                _uiState.value = RegistrationUiState.Success
            } catch (e: Exception) {
                _uiState.value = RegistrationUiState.Error("Registration failed")
            }
        }
    }
}