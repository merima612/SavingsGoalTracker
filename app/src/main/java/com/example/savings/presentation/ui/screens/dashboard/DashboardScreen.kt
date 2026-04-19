package com.example.savings.presentation.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.savings.R
import com.example.savings.presentation.ui.screens.dashboard.util.Category
import com.example.savings.presentation.ui.screens.dashboard.util.Goal
import com.example.savings.model.HardcodedData
import com.example.savings.presentation.ui.screens.dashboard.components.CategoryItem
import com.example.savings.presentation.ui.screens.dashboard.components.GoalCard
import com.example.savings.presentation.ui.screens.dashboard.components.MonthlyPerformanceCard
import com.example.savings.presentation.navigation.Screen

@Composable
fun DashboardScreen(navController: NavHostController) {
    DashboardScreenContent(
        userName = "Merima",
        categories = HardcodedData.categories,
        goals = HardcodedData.goals,
        onGoalClick = { goal ->
            navController.navigate(Screen.GoalDetails.createRoute(goal.id.toString(), goal.title))
        }
    )
}

@Composable
private fun DashboardScreenContent(
    userName: String,
    categories: List<Category>,
    goals: List<Goal>,
    onGoalClick: (Goal) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.background)
            .padding(dimensionResource(R.dimen.padding_medium)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium))
    ) {
        item {
            Text(
                text = "Welcome back, $userName!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
            ) {
                items(categories) { category ->
                    CategoryItem(
                        category = category,
                        isSelected = category.name == "All",
                        onCategoryClick = { }
                    )
                }
            }
        }

        item {
            Text(
                text = "Monthly Performance",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium))
            ) {
                items(HardcodedData.monthlySavings) { record ->
                    MonthlyPerformanceCard(record = record)
                }
            }
        }

        item {
            Text(
                text = "Your Savings Goals",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.fillMaxWidth()
            )
        }

        items(goals) { goal ->
            GoalCard(
                goal = goal,
                onClick = { onGoalClick(goal) }
            )
        }

        item {
            if (goals.isEmpty()) {
                Text("No goals available", style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(modifier = Modifier.height(50.dp))
        }
    }
}