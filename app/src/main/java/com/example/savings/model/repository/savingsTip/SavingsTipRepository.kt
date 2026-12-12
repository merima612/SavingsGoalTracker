package com.example.savings.model.repository.savingsTip

import com.example.savings.model.data.remote.dto.SavingsTipDto

interface SavingsTipRepository {
    suspend fun getSavingsTips(): List<SavingsTipDto>
    suspend fun addSavingsTip(tip: SavingsTipDto): SavingsTipDto
}