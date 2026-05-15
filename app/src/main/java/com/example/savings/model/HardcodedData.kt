package com.example.savings.model

import com.example.savings.presentation.ui.screens.dashboard.util.Category
import com.example.savings.presentation.ui.screens.dashboard.util.Goal
import com.example.savings.presentation.ui.screens.profile.util.Transaction
import com.example.savings.presentation.ui.screens.dashboard.util.MonthlySaving
object HardcodedData {
    val categories = listOf(
        _root_ide_package_.com.example.savings.presentation.ui.screens.dashboard.util.Category(
            1,
            "All"
        ),
        _root_ide_package_.com.example.savings.presentation.ui.screens.dashboard.util.Category(
            2,
            "Travel"
        ),
        _root_ide_package_.com.example.savings.presentation.ui.screens.dashboard.util.Category(
            3,
            "Food"
        ),
        _root_ide_package_.com.example.savings.presentation.ui.screens.dashboard.util.Category(
            4,
            "Tech"
        ),
        _root_ide_package_.com.example.savings.presentation.ui.screens.dashboard.util.Category(
            5,
            "Emergency"
        )
    )

    val goals = listOf(
        _root_ide_package_.com.example.savings.presentation.ui.screens.dashboard.util.Goal(
            1,
            "New Laptop",
            2500.0,
            500.0
        ),
        _root_ide_package_.com.example.savings.presentation.ui.screens.dashboard.util.Goal(
            2,
            "Summer Trip",
            1200.0,
            1200.0
        ),
        _root_ide_package_.com.example.savings.presentation.ui.screens.dashboard.util.Goal(
            3,
            "Emergency Fund",
            5000.0,
            1500.0
        )
    )

    val transactions = listOf(
        _root_ide_package_.com.example.savings.presentation.ui.screens.profile.util.Transaction(
            1,
            1,
            100.0,
            "2026-04-10"
        ),
        _root_ide_package_.com.example.savings.presentation.ui.screens.profile.util.Transaction(
            2,
            3,
            50.0,
            "2026-04-12"
        ),
        _root_ide_package_.com.example.savings.presentation.ui.screens.profile.util.Transaction(
            3,
            1,
            250.0,
            "2026-04-15"
        )
    )

    val currentUserName = "Merima Durak"
    val currentUserOccupation = "Student / SE"
    val currentUserCurrency = "BAM"

    val monthlySavings = listOf(
        _root_ide_package_.com.example.savings.presentation.ui.screens.dashboard.util.MonthlySaving(
            "April '26",
            1250.0
        ),
        _root_ide_package_.com.example.savings.presentation.ui.screens.dashboard.util.MonthlySaving(
            "March '26",
            450.0
        ),
        _root_ide_package_.com.example.savings.presentation.ui.screens.dashboard.util.MonthlySaving(
            "February '26",
            -50.0
        ),
        _root_ide_package_.com.example.savings.presentation.ui.screens.dashboard.util.MonthlySaving(
            "January '26",
            1100.0
        ),
        _root_ide_package_.com.example.savings.presentation.ui.screens.dashboard.util.MonthlySaving(
            "Last Year",
            15000.0
        )
    )
}