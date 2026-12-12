package com.example.savings.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val PremiumColorScheme = darkColorScheme(
    primary = TealPrimary,
    secondary = Gray,
    tertiary = PremiumWhite,
    background = DarkOnyx,
    surface = DeepGraphite,
    onPrimary = Color.Black,
    onBackground = PremiumWhite,
    onSurface = PremiumWhite,
    surfaceVariant = DeepGraphite,
    onSurfaceVariant = PremiumWhite.copy(alpha = 0.7f)
)

@Composable
fun MobileLab1Theme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = PremiumColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}