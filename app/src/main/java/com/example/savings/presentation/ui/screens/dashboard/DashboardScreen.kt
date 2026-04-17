package com.example.savings.presentation.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontWeight
import com.example.savings.R
import com.example.savings.model.Category
import com.example.savings.model.Goal
import com.example.savings.model.HardcodedData
import com.example.savings.presentation.ui.screens.dashboard.components.CategoryItem
import com.example.savings.presentation.ui.screens.dashboard.components.GoalCard

@Composable
fun DashboardScreen() {
    DashboardScreenContent(
        userName = "Merima",
        categories = HardcodedData.categories,
        goals = HardcodedData.goals
    )
}

@Composable
private fun DashboardScreenContent(
    userName: String,
    categories: List<Category>,
    goals: List<Goal>,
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
                    onCategoryClick = { /* Za sada ništa */ }
                )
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
                    onClick = { /* Navigacija će ići ovdje */ }
                )
            }
        }
    }
}