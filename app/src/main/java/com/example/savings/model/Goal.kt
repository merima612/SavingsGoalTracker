package com.example.savings.model

data class Goal(
    val id: Int,
    val title: String,
    val targetAmount: Double,
    val currentAmount: Double
)