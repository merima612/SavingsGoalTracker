package com.example.savings.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val PremiumColorScheme = darkColorScheme(
    primary = _root_ide_package_.com.example.savings.presentation.theme.DarkGray,
    secondary = _root_ide_package_.com.example.savings.presentation.theme.Gray,
    tertiary = _root_ide_package_.com.example.savings.presentation.theme.PremiumWhite,
    background = _root_ide_package_.com.example.savings.presentation.theme.DarkOnyx,
    surface = _root_ide_package_.com.example.savings.presentation.theme.DeepGraphite,
    onPrimary = Color.Black,
    onBackground = _root_ide_package_.com.example.savings.presentation.theme.PremiumWhite,
    onSurface = _root_ide_package_.com.example.savings.presentation.theme.PremiumWhite
)

@Composable
fun MobileLab1Theme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme =
        _root_ide_package_.com.example.savings.presentation.theme.PremiumColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = _root_ide_package_.com.example.savings.presentation.theme.Typography,
        content = content
    )
}