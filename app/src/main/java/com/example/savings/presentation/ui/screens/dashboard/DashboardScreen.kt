package com.example.savings.presentation.ui.screens.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.savings.presentation.theme.MobileLab1Theme
import com.example.savings.presentation.viewmodel.DashboardViewModel
import com.example.savings.presentation.ui.components.CategoryItem
import com.example.savings.presentation.ui.components.GoalCard
import com.example.savings.presentation.ui.components.EmptyGoalsState
import com.example.savings.presentation.ui.screens.add_goal.AddGoalScreen

@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel = viewModel()
) {

    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Welcome back, Merima!",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Categories", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(uiState.categories) { category ->
                CategoryItem(
                    category = category,
                    isSelected = uiState.selectedCategory?.id == category.id,
                    onCategoryClick = { viewModel.selectCategory(it) }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Your Savings Goals", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))

        if (uiState.goals.isEmpty()) {
            EmptyGoalsState()
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(uiState.goals) { goal ->
                    GoalCard(
                        goal = goal,
                        onClick = { /* Ovdje ćemo u Labu 7 dodati navigaciju na detalje */ }
                    )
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