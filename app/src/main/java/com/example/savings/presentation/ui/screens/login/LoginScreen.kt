package com.example.savings.ui.screens.login

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.savings.presentation.ui.components.*

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    onNavigateToRegister: () -> Unit = {},
    onLoginSuccess: () -> Unit = {}
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AuthHeader(
            title = "Welcome Back",
            subtitle = "Login to continue your journey"
        )

        Spacer(modifier = Modifier.height(32.dp))

        AuthTextField(
            value = email,
            onValueChange = { email = it },
            label = "Email",
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        PasswordTextField(
            value = password,
            onValueChange = { password = it },
            label = "Password"
        )

        Spacer(modifier = Modifier.height(24.dp))

        AuthPrimaryButton(
            text = "Login",
            onClick = onLoginSuccess
        )

        Spacer(modifier = Modifier.height(24.dp))
        AuthDivider()
        Spacer(modifier = Modifier.height(24.dp))

        SocialSignInButton(
            text = "Continue with Google",
            onClick = { },
            icon = { GoogleIcon() }
        )

        Spacer(modifier = Modifier.height(12.dp))

        SocialSignInButton(
            text = "Continue with Apple",
            onClick = { },
            icon = { AppleIcon() }
        )

        Spacer(modifier = Modifier.height(32.dp))

        AuthFooterText(
            normalText = "Don’t have an account? ",
            actionText = "Register",
            onActionClick = onNavigateToRegister
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen()
}