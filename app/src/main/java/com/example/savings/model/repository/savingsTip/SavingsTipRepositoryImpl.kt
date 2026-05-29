package com.example.savings.model.repository.savingsTip

import com.example.savings.model.data.remote.api.SavingsApi
import com.example.savings.model.data.remote.dto.SavingsTipDto
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SavingsTipRepositoryImpl @Inject constructor(
    private val savingsApi: SavingsApi
) : SavingsTipRepository {

    override suspend fun getSavingsTips(): List<SavingsTipDto> {
        return listOf(
            SavingsTipDto(
                id = 1,
                title = "The 50/30/20 Rule",
                content = "Allocate your income: 50% for essential needs, 30% for wants, and set aside 20% immediately for your savings goals.",
                category = "Budget"
            ),
            SavingsTipDto(
                id = 2,
                title = "Avoid Impulse Buying",
                content = "Before making an unplanned purchase, wait 24 hours. If you still feel it is necessary, only then go ahead and buy it.",
                category = "Shopping"
            ),
            SavingsTipDto(
                id = 3,
                title = "Automate Your Savings",
                content = "Set up a standing order on your bank account to automatically transfer a fixed amount to your savings account on the first of every month.",
                category = "Strategy"
            )
        )
    }

    override suspend fun addSavingsTip(tip: SavingsTipDto): SavingsTipDto {
        return tip
    }
}