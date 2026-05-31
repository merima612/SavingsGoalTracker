package com.example.savings.presentation.view_model.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.savings.model.repository.goal.GoalRepository
import com.example.savings.model.repository.category.CategoryRepository
import com.example.savings.model.repository.monthlySavings.MonthlySavingsRepository
import com.example.savings.model.repository.savingsTip.SavingsTipRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import java.io.IOException
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: GoalRepository,
    private val monthlyRepository: MonthlySavingsRepository,
    private val categoryRepository: CategoryRepository,
    private val savingsTipRepository: SavingsTipRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<DashboardUiState>(DashboardUiState.Init)
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            _uiState.value = DashboardUiState.Loading
            try {
                val tipsList = try {
                    savingsTipRepository.getSavingsTips()
                } catch (e: IOException) {
                    emptyList()
                } catch (e: Exception) {
                    emptyList()
                }

                combine(
                    categoryRepository.getAllCategories(),
                    repository.getAllGoals(),
                    monthlyRepository.getAllMonthlySavings()
                ) { categories, goals, monthly ->

                    val currentSelectedId = (_uiState.value as? DashboardUiState.Success)?.selectedCategoryId
                        ?: categories.firstOrNull()?.id

                    val filteredGoals = if (currentSelectedId != null) {
                        goals.filter { it.categoryId == currentSelectedId }
                    } else {
                        goals
                    }

                    DashboardUiState.Success(
                        categories = categories,
                        goals = filteredGoals,
                        monthlySavings = monthly,
                        savingsTips = tipsList,
                        selectedCategoryId = currentSelectedId,
                        userName = "Merima"
                    )
                }.collect { combinedState ->
                    _uiState.value = combinedState
                }

            } catch (e: Exception) {
                _uiState.value = DashboardUiState.Error("Failed to sync data: ${e.message}")
            }
        }
    }

    fun selectCategory(categoryId: Int) {

        viewModelScope.launch {
            val currentState = _uiState.value
            if (currentState is DashboardUiState.Success) {
                _uiState.value = DashboardUiState.Loading

                combine(
                    categoryRepository.getAllCategories(),
                    repository.getAllGoals(),
                    monthlyRepository.getAllMonthlySavings()
                ) { categories, goals, monthly ->
                    val filteredGoals = goals.filter { it.categoryId == categoryId }

                    DashboardUiState.Success(
                        categories = categories,
                        goals = filteredGoals,
                        monthlySavings = monthly,
                        savingsTips = currentState.savingsTips,
                        selectedCategoryId = categoryId,
                        userName = currentState.userName
                    )
                }.collect { updatedState ->
                    _uiState.value = updatedState
                }
            }
        }
    }
}