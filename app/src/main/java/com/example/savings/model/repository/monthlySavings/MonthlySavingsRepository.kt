package com.example.savings.model.repository.monthlySavings

import com.example.savings.model.data.local.entity.MonthlySavingEntity
import kotlinx.coroutines.flow.Flow

interface MonthlySavingsRepository {
    fun getAllMonthlySavings(): Flow<List<MonthlySavingEntity>>
    suspend fun updateMonthlySaving(saving: MonthlySavingEntity)
    suspend fun insertMonthlySaving(saving: MonthlySavingEntity)
    suspend fun deleteAllMonthlySavings()
}