package com.example.savings.presentation.ui.screens.details

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.savings.presentation.view_model.details.GoalDetailsUiState
import com.example.savings.presentation.view_model.details.GoalDetailsViewModel

@Composable
fun DetailsScreen(
    id: String?,
    title: String?,
    onBack: () -> Unit,
    viewModel: GoalDetailsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(id) {
        id?.toIntOrNull()?.let { viewModel.loadGoalDetails(it) }
    }

    DetailsContent(
        uiState = uiState,
        passedTitle = title ?: "Goal",
        onBack = onBack,
        onDelete = {
            id?.toIntOrNull()?.let {
                viewModel.deleteGoal(it) { onBack() }
            }
        }
    )
}

@Composable
fun DetailsContent(
    uiState: GoalDetailsUiState,
    passedTitle: String,
    onBack: () -> Unit,
    onDelete: () -> Unit
) {
    Scaffold { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(text = passedTitle, style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(16.dp))

            when (uiState) {
                is GoalDetailsUiState.Init, is GoalDetailsUiState.Loading -> {
                    CircularProgressIndicator()
                }
                is GoalDetailsUiState.Success -> {
                    Text(text = "Target: ${uiState.goal.targetAmount} $")
                    Text(text = "Current: ${uiState.goal.currentAmount} $")
                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = onDelete,
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                    ) {
                        Text("Delete Goal")
                    }
                }
                is GoalDetailsUiState.Error -> {
                    Text(text = uiState.message, color = MaterialTheme.colorScheme.error)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onBack) { Text("Go Back") }
        }
    }
}