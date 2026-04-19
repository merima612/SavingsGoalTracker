package com.example.savings.presentation.navigation

sealed class Screen(val route: String) {
    data object Dashboard : Screen("dashboard_screen")
    data object Profile : Screen("profile_screen")
    data object AddGoal : Screen("add_goal_screen")

    data object GoalDetails : Screen("goal_details/{goalId}/{goalTitle}") {
        fun createRoute(goalId: String, goalTitle: String): String {
            return "goal_details/$goalId/$goalTitle"
        }
    }
}