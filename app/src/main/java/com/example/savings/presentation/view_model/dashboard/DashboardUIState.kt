package com.example.savings.presentation.view_model.dashboard

import com.example.savings.model.data.local.entity.CategoryEntity
import com.example.savings.model.data.local.entity.GoalEntity
import com.example.savings.model.data.local.entity.MonthlySavingEntity
import com.example.savings.model.data.remote.dto.SavingsTipDto

sealed interface DashboardUiState {
    object Init : DashboardUiState

    object Loading : DashboardUiState

    data class Success(
        val userName: String = "Merima Durak",
        val categories: List<CategoryEntity>,
        val goals: List<GoalEntity>,
        val monthlySavings: List<MonthlySavingEntity> = emptyList(),
        val savingsTips: List<SavingsTipDto> = emptyList(),
        val selectedCategoryId: Int? = null
    ) : DashboardUiState

    data class Error(val message: String) : DashboardUiState
}