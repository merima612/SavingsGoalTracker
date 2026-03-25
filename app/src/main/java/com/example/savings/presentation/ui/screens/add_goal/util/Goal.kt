package com.example.savings.presentation.ui.screens.add_goal.util

data class Goal(
    val title: String,
    val targetAmount: Double,
    val currentAmount: Double = 0.0
)