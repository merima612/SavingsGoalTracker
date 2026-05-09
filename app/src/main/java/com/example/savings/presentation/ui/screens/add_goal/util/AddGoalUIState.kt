package com.example.savings.presentation.ui.screens.add_goal.util

data class AddGoalUIState(
    val title: String = "",
    val targetAmount: String = "",
    val titleError: String? = null,
    val amountError: String? = null
)