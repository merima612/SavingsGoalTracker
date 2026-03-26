package com.example.savings.ui.screens.login

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.savings.R
import com.example.savings.presentation.ui.components.AuthHeader
import com.example.savings.presentation.ui.components.AuthTextField
import com.example.savings.presentation.ui.components.PasswordTextField

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    onNavigateToRegister: () -> Unit = {}
) {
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
            value = "",
            onValueChange = {},
            label = "Email",
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
            isError = false,
            errorMessage = null
        )

        Spacer(modifier = Modifier.height(16.dp))


        PasswordTextField(
            value = "",
            onValueChange = {},
            label = "Password",
            isError = false,
            errorMessage = null
        )

        Spacer(modifier = Modifier.height(24.dp))


        AuthPrimaryButton(
            text = "Login",
            onClick = { }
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

@Composable
fun AuthPrimaryButton(
    text: String,
    onClick: () -> Unit,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(text = text, style = MaterialTheme.typography.titleMedium)
    }
}

@Composable
fun GoogleIcon() {
    Icon(
        painter = painterResource(id = R.drawable.google_icon),
        contentDescription = "Google",
        tint = Color.Unspecified
    )
}

@Composable
fun AppleIcon() {
    Icon(
        painter = painterResource(id = R.drawable.apple_icon),
        contentDescription = "Apple",
        tint = Color.Unspecified
    )
}

@Composable
fun SocialSignInButton(
    text: String,
    icon: @Composable () -> Unit,
    onClick: () -> Unit
) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(12.dp),
        border = ButtonDefaults.outlinedButtonBorder.copy(width = 1.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            icon()
            Spacer(modifier = Modifier.width(12.dp))
            Text(text = text, color = Color.Black)
        }
    }
}

@Composable
fun AuthDivider() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        HorizontalDivider(modifier = Modifier.weight(1f), color = Color.LightGray)
        Text(
            text = " OR ",
            modifier = Modifier.padding(horizontal = 16.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )
        HorizontalDivider(modifier = Modifier.weight(1f), color = Color.LightGray)
    }
}

@Composable
fun AuthFooterText(
    normalText: String,
    actionText: String,
    onActionClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        Text(text = normalText, color = Color.Gray)
        TextButton(
            onClick = onActionClick,
            contentPadding = PaddingValues(0.dp)
        ) {
            Text(
                text = actionText,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen()
}