package com.example.savings.presentation.ui.screens.details

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.savings.presentation.view_model.details.GoalDetailsUiState
import com.example.savings.presentation.view_model.details.GoalDetailsViewModel

@Composable
fun DetailsScreen(
    id: String?,
    title: String?,
    onBack: () -> Unit,
    viewModel: GoalDetailsViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Pokretanje učitavanja čim se ekran otvori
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
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text(text = passedTitle, style = MaterialTheme.typography.headlineMedium)

            when (uiState) {
                is GoalDetailsUiState.Loading -> CircularProgressIndicator()
                is GoalDetailsUiState.Success -> {
                    Text(text = "Target: ${uiState.goal.targetAmount} $")
                    Text(text = "Current: ${uiState.goal.currentAmount} $")

                    Button(
                        onClick = onDelete,
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                    ) {
                        Text("Delete Goal")
                    }
                }
                is GoalDetailsUiState.Error -> Text(uiState.message)
            }

            Button(onClick = onBack) { Text("Go Back") }
        }
    }
}