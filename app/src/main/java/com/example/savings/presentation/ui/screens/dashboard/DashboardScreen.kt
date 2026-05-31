package com.example.savings.presentation.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.savings.R
import com.example.savings.model.data.local.entity.CategoryEntity
import com.example.savings.model.data.local.entity.GoalEntity
import com.example.savings.model.data.local.entity.MonthlySavingEntity
import com.example.savings.presentation.ui.screens.dashboard.components.CategoryItem
import com.example.savings.presentation.ui.screens.dashboard.components.GoalCard
import com.example.savings.presentation.ui.screens.dashboard.components.MonthlyPerformanceCard
import com.example.savings.presentation.ui.screens.dashboard.components.SavingsTipCard
import com.example.savings.presentation.navigation.Screen
import com.example.savings.presentation.view_model.dashboard.DashboardUiState
import com.example.savings.presentation.view_model.dashboard.DashboardViewModel

@Composable
fun DashboardScreen(
    navController: NavHostController,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(Screen.AddGoal.route) },
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Goal")
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(color = MaterialTheme.colorScheme.background)
        ) {
            DashboardContent(
                uiState = uiState,
                onGoalClick = { goal ->
                    navController.navigate(Screen.GoalDetails.createRoute(goal.id.toString(), goal.title))
                },
                onCategoryClick = { category ->
                    viewModel.selectCategory(category.id)
                },
                onRetry = { viewModel.loadData() }
            )
        }
    }
}

@Composable
fun DashboardContent(
    uiState: DashboardUiState,
    onGoalClick: (GoalEntity) -> Unit,
    onCategoryClick: (CategoryEntity) -> Unit,
    onRetry: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        when (uiState) {
            is DashboardUiState.Init, is DashboardUiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is DashboardUiState.Error -> {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = uiState.message, color = MaterialTheme.colorScheme.error)
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(onClick = onRetry) { Text("Try Again") }
                }
            }
            is DashboardUiState.Success -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(dimensionResource(R.dimen.padding_medium)),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium))
                ) {
                    item {
                        Text(
                            text = "Welcome back, ${uiState.userName}!",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    item {
                        LazyRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small))
                        ) {
                            items(uiState.categories) { category ->
                                CategoryItem(
                                    category = category,
                                    isSelected = category.id == uiState.selectedCategoryId,
                                    onCategoryClick = { onCategoryClick(category) }
                                )
                            }
                        }
                    }
                    item {
                        Text(
                            text = "Monthly Performance",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    item {
                        val displayMonthlySavings = if (uiState.monthlySavings.isEmpty()) {
                            listOf(
                                MonthlySavingEntity(id = 1, month = "January", amount = 1200.0),
                                MonthlySavingEntity(id = 2, month = "February", amount = 450.0),
                                MonthlySavingEntity(id = 3, month = "March", amount = 0.0)
                            )
                        } else {
                            uiState.monthlySavings
                        }

                        LazyRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium))
                        ) {
                            items(displayMonthlySavings) { record ->
                                MonthlyPerformanceCard(record = record)
                            }
                        }
                    }

                    item {
                        Text(
                            text = "Your Savings Goals",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    items(uiState.goals) { goal ->
                        GoalCard(
                            goal = goal,
                            onClick = { onGoalClick(goal) }
                        )
                    }

                    item {
                        if (uiState.goals.isEmpty()) {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .padding(16.dp)
                                        .fillMaxWidth(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("No goals available for this category", style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                        }
                    }

                    if (uiState.savingsTips.isNotEmpty()) {
                        item {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Daily Savings Insights (Live API)",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        items(uiState.savingsTips) { tip ->
                            SavingsTipCard(tip = tip)
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(70.dp))
                    }
                }
            }
        }
    }
}