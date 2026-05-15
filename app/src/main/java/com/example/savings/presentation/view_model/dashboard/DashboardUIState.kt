package com.example.savings.presentation.view_model.dashboard

import com.example.savings.presentation.ui.screens.dashboard.util.Category
import com.example.savings.presentation.ui.screens.dashboard.util.Goal
import com.example.savings.presentation.ui.screens.dashboard.util.MonthlySaving

sealed interface DashboardUiState {
    data object Loading : DashboardUiState

    data class Success(
        val userName: String = "Merima",
        val categories: List<Category> = emptyList(),
        val goals: List<Goal> = emptyList(),
        val monthlySavings: List<MonthlySaving> = emptyList(),
        val selectedCategoryId: Int = 1
    ) : DashboardUiState

    data class Error(val message: String) : DashboardUiState
}