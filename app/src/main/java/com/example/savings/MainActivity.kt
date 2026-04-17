package com.example.savings
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.savings.presentation.theme.MobileLab1Theme
import com.example.savings.presentation.ui.screens.add_goal.AddGoalScreen
import com.example.savings.presentation.ui.screens.profile.ProfileScreen
import com.example.savings.presentation.ui.screens.dashboard.DashboardScreen
import com.example.savings.ui.screens.login.LoginScreen
import com.example.savings.ui.screens.signup.SignupScreen


class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MobileLab1Theme {
                var currentScreen by remember { mutableIntStateOf(0) }

                Scaffold(
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                selected = currentScreen == 0,
                                onClick = { currentScreen = 0 },
                                label = { Text("Home") },
                                icon = { Icon(Icons.Default.Home, contentDescription = null) }
                            )
                            NavigationBarItem(
                                selected = currentScreen == 1,
                                onClick = { currentScreen = 1 },
                                label = { Text("Add") },
                                icon = { Icon(Icons.Default.Add, contentDescription = null) }
                            )
                            NavigationBarItem(
                                selected = currentScreen == 2,
                                onClick = { currentScreen = 2 },
                                label = { Text("Stats") },
                                icon = { Icon(Icons.Default.List, contentDescription = null) }
                            )
                            NavigationBarItem(
                                selected = currentScreen == 3,
                                onClick = { currentScreen = 3 },
                                label = { Text("Profile") },
                                icon = { Icon(Icons.Default.Person, contentDescription = null) }
                            )
                            NavigationBarItem(
                                selected = currentScreen == 4,
                                onClick = { currentScreen = 4 },
                                label = { Text("Details") },
                                icon = { Icon(Icons.Default.Info, contentDescription = null) }
                            )
                        }
                    }
                ) { innerPadding ->
                    Surface(modifier = Modifier.padding(innerPadding)) {
                        /*when (currentScreen) {
                            0 -> _root_ide_package_.com.example.savings.presentation.ui.ui.screens.dashboard.DashboardScreen()
                            1 -> _root_ide_package_.com.example.savings.presentation.ui.ui.screens.add_goal.AddGoalScreen(
                                viewModel
                            )

                            2 -> _root_ide_package_.com.example.savings.presentation.ui.ui.screens.login.StatsScreen(
                                totalPlanned = 1000.0,
                                totalSaved = 450.0
                            )
                            3 -> _root_ide_package_.com.example.savings.presentation.ui.ui.screens.profile.ProfileScreen()
                            4 -> {

                                if (viewModel.goals.isNotEmpty()) {
                                    _root_ide_package_.com.example.savings.presentation.ui.ui.screens.signup.DetailsScreen(
                                        goal = viewModel.goals[0]
                                    )
                                } else {
                                    Text(
                                        modifier = Modifier.padding(16.dp),
                                        text = "Add a goal first to see details!"
                                    )
                                }
                            }
                        }*/
                    }
                }
            }
        }
    }
}/*
@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    MobileLab1Theme {
        DashboardScreen()
    }
}
@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    MobileLab1Theme {
        AddGoalScreen()
    }
}
*//*
@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    MobileLab1Theme {
        ProfileScreen()
    }
}
@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    MobileLab1Theme {
        LoginScreen {  }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    MobileLab1Theme {
        SignupScreen {  }
    }
}

*/
