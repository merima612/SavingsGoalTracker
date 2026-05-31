package com.example.savings.presentation.view_model.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.savings.model.repository.goal.GoalRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GoalDetailsViewModel @Inject constructor(
    private val repository: GoalRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<GoalDetailsUiState>(GoalDetailsUiState.Init)
    val uiState: StateFlow<GoalDetailsUiState> = _uiState.asStateFlow()

    fun loadGoalDetails(id: Int) {
        viewModelScope.launch {
            _uiState.value = GoalDetailsUiState.Loading
            try {
                val goal = repository.getGoalById(id)
                if (goal != null) {
                    _uiState.value = GoalDetailsUiState.Success(goal)
                } else {
                    _uiState.value = GoalDetailsUiState.Error("Goal not found")
                }
            } catch (e: Exception) {
                _uiState.value = GoalDetailsUiState.Error("An unexpected error occurred")
            }
        }
    }

    fun addMoney(goalId: Int, amount: Double) {
        val currentState = _uiState.value
        if (currentState is GoalDetailsUiState.Success) {
            viewModelScope.launch {
                try {
                    val updatedGoal = currentState.goal.copy(
                        currentAmount = currentState.goal.currentAmount + amount
                    )

                    repository.updateGoal(updatedGoal)

                    _uiState.value = GoalDetailsUiState.Success(updatedGoal)
                } catch (e: Exception) {
                    _uiState.value = GoalDetailsUiState.Error("Failed to update savings amount")
                }
            }
        }
    }

    fun deleteGoal(goalId: Int, onDeleteSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                val goal = repository.getGoalById(goalId)
                if (goal != null) {
                    repository.deleteGoal(goal)
                    onDeleteSuccess()
                } else {
                    _uiState.value = GoalDetailsUiState.Error("Cannot delete: Goal not found")
                }
            } catch (e: Exception) {
                _uiState.value = GoalDetailsUiState.Error("Failed to delete goal")
            }
        }
    }
}