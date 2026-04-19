package com.example.savings.model

import com.example.savings.presentation.ui.screens.dashboard.util.Category
import com.example.savings.presentation.ui.screens.dashboard.util.Goal
import com.example.savings.presentation.ui.screens.profile.util.Transaction
import com.example.savings.presentation.ui.screens.dashboard.util.MonthlySaving
object HardcodedData {
    val categories = listOf(
        Category(1, "All"),
        Category(2, "Travel"),
        Category(3, "Food"),
        Category(4, "Tech"),
        Category(5, "Emergency")
    )

    val goals = listOf(
        Goal(1, "New Laptop", 2500.0, 500.0),
        Goal(2, "Summer Trip", 1200.0, 1200.0),
        Goal(3, "Emergency Fund", 5000.0, 1500.0)
    )

    val transactions = listOf(
        Transaction(1, 1, 100.0, "2026-04-10"),
        Transaction(2, 3, 50.0, "2026-04-12"),
        Transaction(3, 1, 250.0, "2026-04-15")
    )

    val currentUserName = "Merima Durak"
    val currentUserOccupation = "Student / SE"
    val currentUserCurrency = "BAM"

    val monthlySavings = listOf(
        MonthlySaving("April '26", 1250.0),
        MonthlySaving("March '26", 450.0),
        MonthlySaving("February '26", -50.0),
        MonthlySaving("January '26", 1100.0),
        MonthlySaving("Last Year", 15000.0)
    )
}
