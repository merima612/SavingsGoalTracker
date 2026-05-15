package com.example.savings.presentation.view_model.add_goal

sealed interface AddGoalUiState {
    data object Init : AddGoalUiState
    data object Loading : AddGoalUiState
    data object Success : AddGoalUiState

    data class InputError(
        val title: String = "",
        val amount: String = "",
        val titleError: String? = null,
        val amountError: String? = null,
        val isInputValid: Boolean = false
    ) : AddGoalUiState

    data class Error(val message: String) : AddGoalUiState
}