package com.example.savings.presentation.view_model.add_goal

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.savings.model.data.local.entity.GoalEntity
import com.example.savings.model.repository.goal.GoalRepository
import com.example.savings.presentation.utils.AuthValidators
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddGoalViewModel @Inject constructor(
    private val repository: GoalRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<AddGoalUiState>(AddGoalUiState.InputForm())
    val uiState: StateFlow<AddGoalUiState> = _uiState.asStateFlow()

    fun onTitleChange(newTitle: String) = updateInput { it.copy(title = newTitle) }
    fun onAmountChange(newAmount: String) = updateInput { it.copy(amount = newAmount) }

    private fun updateInput(update: (AddGoalUiState.InputForm) -> AddGoalUiState.InputForm) {
        val currentState = _uiState.value
        if (currentState is AddGoalUiState.InputForm) {
            val updated = update(currentState)
            val tError = AuthValidators.validateGoalTitle(updated.title)
            val aError = AuthValidators.validateAmount(updated.amount)
            val valid = tError == null && aError == null && updated.title.isNotBlank()

            _uiState.value = updated.copy(
                titleError = tError, amountError = aError, isInputValid = valid
            )
        }
    }

    fun saveGoal() {
        val currentState = _uiState.value
        if (currentState is AddGoalUiState.InputForm && currentState.isInputValid) {
            viewModelScope.launch {
                _uiState.value = AddGoalUiState.Loading
                try {
                    val newGoal = GoalEntity(
                        title = currentState.title,
                        targetAmount = currentState.amount.toDoubleOrNull() ?: 0.0,
                        currentAmount = 0.0,
                        deadline = "2026-12-31",
                        categoryId = 1
                    )
                    repository.addGoal(newGoal)
                    _uiState.value = AddGoalUiState.Success
                } catch (e: Exception) {
                    _uiState.value = AddGoalUiState.Error("Failed to save goal")
                }
            }
        }
    }
}