package com.example.savings.ui.screens.signup

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.savings.ui.screens.signup.components.SignupInput
import com.example.savings.presentation.view_model.auth.signup.SignupViewModel
import com.example.savings.presentation.view_model.auth.signup.RegistrationUiState
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun SignupScreen(
    onSignupSuccess: () -> Unit,
    onLoginClick: () -> Unit,
    viewModel: SignupViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(uiState) {
        if (uiState is RegistrationUiState.Success) {
            onSignupSuccess()
        }
    }

    SignupContent(
        uiState = uiState,
        email = viewModel.email,
        password = viewModel.password,
        confirmPassword = viewModel.confirmPassword,
        occupation = viewModel.occupation,
        onEmailChange = { viewModel.email = it },
        onPasswordChange = { viewModel.password = it },
        onConfirmPasswordChange = { viewModel.confirmPassword = it },
        onOccupationChange = { viewModel.occupation = it },
        isFormValid = viewModel.isFormValid,
        onSignupClick = { viewModel.onSignupClick() },
        onLoginClick = onLoginClick
    )
}

@Composable
fun SignupContent(
    uiState: RegistrationUiState,
    email: String,
    password: String,
    confirmPassword: String,
    occupation: String,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onConfirmPasswordChange: (String) -> Unit,
    onOccupationChange: (String) -> Unit,
    isFormValid: Boolean,
    onSignupClick: () -> Unit,
    onLoginClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Create Account",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                when (uiState) {
                    is RegistrationUiState.Loading -> {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(48.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                    else -> {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            SignupInput(
                                value = email,
                                onValueChange = onEmailChange,
                                label = "Email Address"
                            )

                            SignupInput(
                                value = occupation,
                                onValueChange = onOccupationChange,
                                label = "Occupation (e.g. IT Student)"
                            )

                            SignupInput(
                                value = password,
                                onValueChange = onPasswordChange,
                                label = "Password",
                                isPassword = true
                            )

                            SignupInput(
                                value = confirmPassword,
                                onValueChange = onConfirmPasswordChange,
                                label = "Confirm Password",
                                isPassword = true
                            )

                            if (confirmPassword.isNotBlank() && password != confirmPassword) {
                                Text(
                                    text = "Passwords do not match",
                                    color = MaterialTheme.colorScheme.error,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                            if (uiState is RegistrationUiState.Error) {
                                Text(
                                    text = uiState.message,
                                    color = MaterialTheme.colorScheme.error,
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(vertical = 4.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            Button(
                                onClick = onSignupClick,
                                enabled = isFormValid,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("Sign Up", style = MaterialTheme.typography.titleMedium)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            TextButton(onClick = onLoginClick) {
                Text("Already have an account? Log In", color = MaterialTheme.colorScheme.secondary)
            }
        }
    }
}