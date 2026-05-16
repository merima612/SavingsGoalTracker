package com.example.savings.presentation.view_model.details

import com.example.savings.model.data.local.entity.GoalEntity

sealed interface GoalDetailsUiState {
    data object Init : GoalDetailsUiState
    data object Loading : GoalDetailsUiState
    data class Success(val goal: GoalEntity) : GoalDetailsUiState
    data class Error(val message: String) : GoalDetailsUiState
}