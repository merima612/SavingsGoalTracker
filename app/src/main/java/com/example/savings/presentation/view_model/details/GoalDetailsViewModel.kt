package com.example.savings.presentation.view_model.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GoalDetailsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<GoalDetailsUiState>(GoalDetailsUiState.Loading)
    val uiState: StateFlow<GoalDetailsUiState> = _uiState.asStateFlow()

    fun loadGoalDetails(id: Int) {
        viewModelScope.launch {
            _uiState.value = GoalDetailsUiState.Loading
            // repository.getGoalById(id)
        }
    }

    fun deleteGoal(goalId: Int, onDeleteSuccess: () -> Unit) {
        viewModelScope.launch {
            // repository.deleteGoal(goalId)
            onDeleteSuccess()
        }
    }
}