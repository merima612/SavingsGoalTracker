package com.example.savings.presentation.utils

import android.util.Patterns

object AuthValidators {

    fun validateEmail(email: String): String? {
        return when {
            email.isBlank() -> "Email is required"
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Please enter a valid email address"
            else -> null
        }
    }

    fun validatePassword(password: String): String? {
        return when {
            password.isBlank() -> "Password is required"
            password.length < 6 -> "Password must be at least 6 characters long"
            else -> null
        }
    }

    fun validateConfirmPassword(password: String, confirmPassword: String): String? {
        return when {
            confirmPassword.isBlank() -> "Please confirm your password"
            confirmPassword != password -> "Passwords do not match"
            else -> null
        }
    }

    fun validateFullName(fullName: String): String? {
        return if (fullName.isBlank()) "Full name is required" else null
    }

    fun validateGoalTitle(title: String): String? {
        return if (title.isBlank()) "Goal title cannot be empty" else null
    }

    fun validateAmount(amount: String): String? {
        val parsedAmount = amount.toDoubleOrNull()
        return when {
            amount.isBlank() -> "Amount is required"
            parsedAmount == null || parsedAmount <= 0 -> "Please enter a valid amount greater than 0"
            else -> null
        }
    }
}