package com.example.savings.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.savings.presentation.ui.screens.dashboard.DashboardScreen
import com.example.savings.presentation.ui.screens.profile.ProfileScreen
import com.example.savings.presentation.ui.screens.add_goal.AddGoalScreen
import com.example.savings.presentation.ui.screens.details.DetailsScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = _root_ide_package_.com.example.savings.presentation.navigation.Screen.Dashboard.route
    ) {
        composable(route = _root_ide_package_.com.example.savings.presentation.navigation.Screen.Dashboard.route) {
            _root_ide_package_.com.example.savings.presentation.ui.screens.dashboard.DashboardScreen(
                navController = navController
            )
        }

        composable(route = _root_ide_package_.com.example.savings.presentation.navigation.Screen.Profile.route) {
            _root_ide_package_.com.example.savings.presentation.ui.screens.profile.ProfileScreen(
                navController = navController
            )
        }

        composable(route = _root_ide_package_.com.example.savings.presentation.navigation.Screen.AddGoal.route) {
            _root_ide_package_.com.example.savings.presentation.ui.screens.add_goal.AddGoalScreen(
                onBackClick = { navController.popBackStack() },
                onSaveSuccess = { navController.popBackStack() }
            )
        }


        composable(
            route = _root_ide_package_.com.example.savings.presentation.navigation.Screen.GoalDetails.route,
            arguments = listOf(
                navArgument("goalId") { type = NavType.StringType },
                navArgument("goalTitle") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val goalId = backStackEntry.arguments?.getString("goalId")
            val goalTitle = backStackEntry.arguments?.getString("goalTitle")

            _root_ide_package_.com.example.savings.presentation.ui.screens.details.DetailsScreen(
                id = goalId,
                title = goalTitle,
                onBack = { navController.popBackStack() }
            )
        }
    }
}