package com.example.savings.presentation.view_model.auth.signup

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.savings.model.data.local.entity.UserEntity
import com.example.savings.model.repository.user.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignupViewModel @Inject constructor(
    private val repository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<RegistrationUiState>(RegistrationUiState.Init)
    val uiState = _uiState.asStateFlow()

    var name by mutableStateOf("")
    var email by mutableStateOf("")
    var password by mutableStateOf("")
    var confirmPassword by mutableStateOf("")
    var occupation by mutableStateOf("")

    val isFormValid: Boolean
        get() = email.contains("@") &&
                password.length >= 6 &&
                password == confirmPassword &&
                occupation.isNotBlank()

    fun onSignupClick() {
        if (!isFormValid) return

        viewModelScope.launch {
            _uiState.value = RegistrationUiState.Loading

            repository.signUp(email, password)
                .onSuccess {

                    try {
                        val newUser = UserEntity(
                            name = name.ifBlank { email.substringBefore("@") },
                            email = email,
                            password = password,
                            occupation = occupation,
                            currency = "BAM"
                        )
                        repository.insertUser(newUser)
                        _uiState.value = RegistrationUiState.Success
                    } catch (e: Exception) {
                        _uiState.value = RegistrationUiState.Success
                    }
                }
                .onFailure { exception ->
                    _uiState.value = RegistrationUiState.Error(exception.localizedMessage ?: "Registration failed.")
                }
        }
    }
}