package com.example.savings.presentation.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.savings.R
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.Color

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
    onClick: () -> Unit,
    icon: @Composable () -> Unit
) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(56.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            icon()
            Spacer(modifier = Modifier.width(12.dp))
            Text(text = text)
        }
    }
}