package com.example.savings.model

data class Category(
    val id: Int,
    val name: String,
    val icon: String
)

data class Goal(
    val id: Int,
    val title: String,
    val targetAmount: Double,
    val currentAmount: Double,
    val categoryId: Int
)

data class Transaction(
    val id: Int,
    val goalId: Int,
    val amount: Double,
    val date: String
)


object HardcodedData {
    val categories = listOf(
        Category(1, "All", "list"),
        Category(2, "Travel", "flight"),
        Category(3, "Food", "restaurant"),
        Category(4, "Tech", "computer"),
        Category(5, "Emergency", "warning")
    )

    val goals = listOf(
        Goal(1, "New Laptop", 2500.0, 500.0, 4),
        Goal(2, "Summer Trip", 1200.0, 1200.0, 2),
        Goal(3, "Emergency Fund", 5000.0, 1500.0, 5)
    )

    val transactions = listOf(
        Transaction(1, 1, 100.0, "2026-04-10"),
        Transaction(2, 3, 50.0, "2026-04-12"),
        Transaction(3, 1, 250.0, "2026-04-15")
    )

    val currentUserName = "Merima Durak"
    val currentUserOccupation = "Student / SE"
    val currentUserCurrency = "BAM"
}