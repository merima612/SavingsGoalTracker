package com.example.savings.presentation.view_model.add_goal

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.savings.presentation.utils.AuthValidators
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AddGoalViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<AddGoalUiState>(AddGoalUiState.InputError())
    val uiState: StateFlow<AddGoalUiState> = _uiState.asStateFlow()

    fun onTitleChange(newTitle: String) {
        updateInput { it.copy(title = newTitle) }
    }

    fun onAmountChange(newAmount: String) {
        updateInput { it.copy(amount = newAmount) }
    }

    private fun updateInput(update: (AddGoalUiState.InputError) -> AddGoalUiState.InputError) {
        val currentState = _uiState.value
        if (currentState is AddGoalUiState.InputError) {
            val updated = update(currentState)
            val tError = AuthValidators.validateGoalTitle(updated.title)
            val aError = AuthValidators.validateAmount(updated.amount)
            val valid = tError == null && aError == null && updated.title.isNotBlank()

            _uiState.value = updated.copy(
                titleError = tError,
                amountError = aError,
                isInputValid = valid
            )
        }
    }

    fun saveGoal() {
        viewModelScope.launch {
            _uiState.value = AddGoalUiState.Loading
            try {
                _uiState.value = AddGoalUiState.Success
            } catch (e: Exception) {
                _uiState.value = AddGoalUiState.Error("Failed to save goal")
            }
        }
    }
}