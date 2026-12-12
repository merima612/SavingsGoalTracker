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
        startDestination = Screen.Dashboard.route // Vraćeno: Aplikacija ponovo kreće od Dashboard-a
    ) {
        composable(route = Screen.Dashboard.route) {
            DashboardScreen(navController = navController)
        }

        composable(route = Screen.Profile.route) {
            ProfileScreen(navController = navController)
        }

        composable(route = Screen.AddGoal.route) {
            AddGoalScreen(
                onBackClick = { navController.popBackStack() },
                onSaveSuccess = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.GoalDetails.route,
            arguments = listOf(
                navArgument("goalId") { type = NavType.StringType },
                navArgument("goalTitle") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val goalId = backStackEntry.arguments?.getString("goalId")
            val goalTitle = backStackEntry.arguments?.getString("goalTitle")

            DetailsScreen(
                id = goalId,
                title = goalTitle,
                onBack = { navController.popBackStack() }
            )
        }
    }
}