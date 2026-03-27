package com.example.savings

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.savings.presentation.theme.MobileLab1Theme
import com.example.savings.presentation.ui.screens.dashboard.DashboardScreen
import com.example.savings.presentation.ui.screens.profile.ProfileScreen
import com.example.savings.presentation.ui.screens.add_goal.AddGoalScreen
import com.example.savings.ui.screens.login.LoginScreen
import com.example.savings.ui.screens.registration.RegistrationScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MobileLab1Theme {

                var currentScreen by remember { mutableIntStateOf(0) }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val screenModifier = Modifier.padding(innerPadding)

                    when (currentScreen) {
                        0 -> LoginScreen(
                            onNavigateToRegister = { currentScreen = 2 },
                            onLoginSuccess = { currentScreen = 1 }
                        )
                        1 -> DashboardScreen()
                        2 -> RegistrationScreen(
                            onNavigateToLogin = { currentScreen = 0 }
                        )
                        3 -> AddGoalScreen()
                        4 -> ProfileScreen()
                    }
                }
            }
        }
    }
}