package com.example.savings.ui.screens.registration

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.savings.presentation.ui.components.*
import com.example.savings.ui.screens.login.LoginScreen
import kotlinx.coroutines.selects.RegistrationFunction

@Composable
fun RegistrationScreen(onNavigateToLogin: () -> Unit = {}) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AuthHeader(
            title = "Create Account",
            subtitle = "Join us and start saving today"
        )

        Spacer(modifier = Modifier.height(32.dp))
        AuthTextField(
            value = "",
            onValueChange = {},
            label = "Full Name",
            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) }
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Email
        AuthTextField(
            value = "",
            onValueChange = {},
            label = "Email",
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) }
        )
        Spacer(modifier = Modifier.height(16.dp))
        PasswordTextField(
            value = "",
            onValueChange = {},
            label = "Password"
        )
        Spacer(modifier = Modifier.height(16.dp))
        PasswordTextField(
            value = "",
            onValueChange = {},
            label = "Confirm Password"
        )

        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = {},
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
        ) {
            Text("Register")
        }

        Spacer(modifier = Modifier.height(24.dp))
        AuthDivider()
        Spacer(modifier = Modifier.height(24.dp))

        SocialSignInButton(
            text = "Sign up with Google",
            icon = { GoogleIcon() },
            onClick = {}
        )

        Spacer(modifier = Modifier.height(32.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Already have an account? ")
            TextButton(onClick = onNavigateToLogin) {
                Text(
                    text = "Login",
                    fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RegistrationScreenPreview() {
    RegistrationScreen()
}