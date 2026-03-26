package com.example.savings.presentation.ui.screens.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.savings.presentation.theme.MobileLab1Theme
import com.example.savings.presentation.ui.screens.add_goal.util.Goal
import com.example.savings.presentation.ui.components.GoalCard
import com.example.savings.presentation.ui.screens.add_goal.AddGoalScreen


@Composable
fun DashboardScreen() {
    val goals = listOf(
        Goal("New Laptop", 1500.0, 200.0),
        Goal("Trip to Paris", 2400.0, 500.0)
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "My Savings Goals",
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 32.dp),
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )

        if (goals.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No goals yet. Tap the button to start!")
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(goals) { goal ->
                    GoalCard(goal = goal)
                }
            }
        }
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun AdGoalScreenPreview() {
    MobileLab1Theme() {
        DashboardScreen()
    }
}