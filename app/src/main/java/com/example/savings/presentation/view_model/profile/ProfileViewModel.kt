package com.example.savings.presentation.view_model.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.savings.model.repository.user.UserRepository
import com.example.savings.model.repository.transaction.TransactionRepository
import com.example.savings.presentation.ui.screens.profile.util.Transaction
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val transactionRepository: TransactionRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<ProfileUiState>(ProfileUiState.Init)
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        loadProfileData()
    }

    fun loadProfileData() {
        viewModelScope.launch {
            _uiState.value = ProfileUiState.Loading
            try {
                val user = userRepository.getUser().firstOrNull()
                val dbEntities = transactionRepository.getTransactionsForGoal(1).firstOrNull() ?: listOf()
                val dateFormatter = SimpleDateFormat("dd.MM.yyyy.", Locale.getDefault())
                val transactionsList = dbEntities.map { entity ->
                    val formattedDate = dateFormatter.format(Date(entity.date))
                    Transaction(
                        id = entity.id,
                        amount = entity.amount,
                        date = formattedDate,
                        goalId = entity.goalId
                    )
                }
                _uiState.value = ProfileUiState.Success(
                    userName = user?.name ?: "User",
                    occupation = user?.occupation ?: "IT Student",
                    currency = user?.currency ?: "BAM",
                    transactions = transactionsList
                )
            } catch (e: Exception) {
                _uiState.value = ProfileUiState.Error("Failed to load profile: ${e.message}")
            }
        }
    }
}