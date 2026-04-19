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
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.background)
            .padding(dimensionResource(R.dimen.padding_medium)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Welcome back, $userName!",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.height_medium)))

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
        ) {
            items(categories) { category ->
                CategoryItem(
                    category = category,
                    isSelected = category.name == "All",
                    onCategoryClick = { /* Kasnije za filtriranje */ }
                )
            }
        }

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.height_medium)))

        Text(
            text = "Quick Tips",
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
        )
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium))
        ) {
            val tips = listOf("Save 5 BAM", "Track Daily", "Set Reminder", "View Stats")
            items(tips) { tip ->
                Card(
                    modifier = Modifier.width(120.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                ) {
                    Text(
                        text = tip,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.height_medium)))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
        ) {
            items(goals) { goal ->
                GoalCard(
                    goal = goal,
                    onClick = { onGoalClick(goal) }
                )
            }
        }
    }
}