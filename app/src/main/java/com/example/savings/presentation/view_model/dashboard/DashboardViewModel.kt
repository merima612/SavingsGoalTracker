package com.example.savings.presentation.view_model.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.savings.model.repository.goal.GoalRepository
import com.example.savings.model.repository.category.CategoryRepository
import com.example.savings.model.repository.monthlySavings.MonthlySavingsRepository
import com.example.savings.model.repository.savingsTip.SavingsTipRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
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
                val categoriesDeferred = async { categoryRepository.getAllCategories().first() }
                val goalsDeferred = async { repository.getAllGoals().first() }
                val monthlyDeferred = async { monthlyRepository.getAllMonthlySavings().first() }
                val tipsDeferred = async { savingsTipRepository.getSavingsTips() }

                val categoriesList = categoriesDeferred.await()
                val goalsList = goalsDeferred.await()
                val monthlyList = monthlyDeferred.await()

                val tipsList = try {
                    tipsDeferred.await()
                } catch (e: IOException) {

                    emptyList()
                } catch (e: Exception) {
                    emptyList()
                }

                _uiState.value = DashboardUiState.Success(
                    categories = categoriesList,
                    goals = goalsList,
                    monthlySavings = monthlyList,
                    savingsTips = tipsList,
                    selectedCategoryId = categoriesList.firstOrNull()?.id
                )
            } catch (e: Exception) {
                _uiState.value = DashboardUiState.Error("Failed to sync data: ${e.message}")
            }
        }
    }

    fun selectCategory(categoryId: Int) {
        val currentState = _uiState.value
        if (currentState is DashboardUiState.Success) {
            _uiState.value = currentState.copy(selectedCategoryId = categoryId)
        }
    }
}