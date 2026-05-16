package com.example.savings.presentation.ui.screens.add_goal

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.savings.presentation.ui.screens.add_goal.components.AddGoalCard
import com.example.savings.presentation.theme.DarkOnyx
import com.example.savings.presentation.view_model.add_goal.AddGoalUiState
import com.example.savings.presentation.view_model.add_goal.AddGoalViewModel

@Composable
fun AddGoalScreen(
    onBackClick: () -> Unit,
    onSaveSuccess: () -> Unit,
    viewModel: AddGoalViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState) {
        if (uiState is AddGoalUiState.Success) {
            onSaveSuccess()
        }
    }

    AddGoalContent(
        uiState = uiState,
        onTitleChange = viewModel::onTitleChange,
        onAmountChange = viewModel::onAmountChange,
        onBackClick = onBackClick,
        onSaveClick = viewModel::saveGoal
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddGoalContent(
    uiState: AddGoalUiState,
    onTitleChange: (String) -> Unit,
    onAmountChange: (String) -> Unit,
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit
) {
    Scaffold(
        containerColor = DarkOnyx,
        topBar = {
            TopAppBar(
                title = { Text("Add New Goal", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            when (uiState) {
                is AddGoalUiState.Loading -> {
                    CircularProgressIndicator(color = Color.White)
                }
                is AddGoalUiState.InputForm -> {
                    AddGoalCard(
                        title = uiState.title,
                        onTitleChange = onTitleChange,
                        amount = uiState.amount,
                        onAmountChange = onAmountChange,
                        amountError = uiState.amountError,
                        isInputValid = uiState.isInputValid,
                        onSaveClick = onSaveClick
                    )
                }
                is AddGoalUiState.Error -> {
                    Text(text = uiState.message, color = Color.Red)
                }
                is AddGoalUiState.Success -> {
                    CircularProgressIndicator(color = Color.White)
                }
            }
        }
    }
}