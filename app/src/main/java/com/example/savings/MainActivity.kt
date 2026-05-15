package com.example.savings

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.savings.presentation.navigation.NavGraph
import com.example.savings.presentation.navigation.Screen
import com.example.savings.presentation.theme.MobileLab1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _root_ide_package_.com.example.savings.presentation.theme.MobileLab1Theme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                Scaffold(
                    bottomBar = {
                        if (currentRoute == _root_ide_package_.com.example.savings.presentation.navigation.Screen.Dashboard.route || currentRoute == _root_ide_package_.com.example.savings.presentation.navigation.Screen.Profile.route || currentRoute == _root_ide_package_.com.example.savings.presentation.navigation.Screen.AddGoal.route) {
                            NavigationBar {
                                NavigationBarItem(
                                    selected = currentRoute == _root_ide_package_.com.example.savings.presentation.navigation.Screen.Dashboard.route,
                                    onClick = {
                                        navController.navigate(_root_ide_package_.com.example.savings.presentation.navigation.Screen.Dashboard.route) {
                                            popUpTo(navController.graph.findStartDestination().id) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    label = { Text("Home") },
                                    icon = { Icon(Icons.Default.Home, contentDescription = null) }
                                )
                                NavigationBarItem(
                                    selected = currentRoute == "add_goal_screen",
                                    onClick = {
                                        navController.navigate("add_goal_screen")
                                    },
                                    label = { Text("Add Goal") },
                                    icon = { Icon(Icons.Default.Add, contentDescription = null) }
                                )
                                NavigationBarItem(
                                    selected = currentRoute == _root_ide_package_.com.example.savings.presentation.navigation.Screen.Profile.route,
                                    onClick = {
                                        navController.navigate(_root_ide_package_.com.example.savings.presentation.navigation.Screen.Profile.route) {
                                            popUpTo(navController.graph.findStartDestination().id) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    label = { Text("Profile") },
                                    icon = { Icon(Icons.Default.Person, contentDescription = null) }
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    Surface(modifier = Modifier.padding(innerPadding)) {
                        _root_ide_package_.com.example.savings.presentation.navigation.NavGraph(
                            navController = navController
                        )
                    }
                }
            }
        }
    }
}