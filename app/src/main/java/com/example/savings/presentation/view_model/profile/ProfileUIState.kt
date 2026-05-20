package com.example.savings.presentation.view_model.profile

import com.example.savings.presentation.ui.screens.profile.util.Transaction

sealed interface ProfileUiState {
    object Init : ProfileUiState
    object Loading : ProfileUiState
    data class Success(
        val userName: String,
        val occupation: String,
        val currency: String,
        val transactions: List<Transaction>
    ) : ProfileUiState
    data class Error(val message: String) : ProfileUiState
}