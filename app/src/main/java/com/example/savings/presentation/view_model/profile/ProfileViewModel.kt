package com.example.savings.presentation.view_model.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.savings.model.HardcodedData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProfileViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<ProfileUiState>(ProfileUiState.Loading)
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        loadProfileData()
    }

    fun loadProfileData() {
        viewModelScope.launch {
            _uiState.value = ProfileUiState.Loading
            try {
                _uiState.value = ProfileUiState.Success(
                    userName = HardcodedData.currentUserName,
                    occupation = HardcodedData.currentUserOccupation,
                    currency = HardcodedData.currentUserCurrency,
                    transactions = HardcodedData.transactions
                )
            } catch (e: Exception) {
                _uiState.value = ProfileUiState.Error("Failed to load profile")
            }
        }
    }
}