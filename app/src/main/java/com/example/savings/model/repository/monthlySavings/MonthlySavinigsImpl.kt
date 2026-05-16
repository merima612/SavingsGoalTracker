package com.example.savings.model.repository.monthlySavings

import com.example.savings.model.data.local.dao.MonthlySavingDao
import com.example.savings.model.data.local.entity.MonthlySavingEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MonthlySavingsRepositoryImpl @Inject constructor(
    private val monthlySavingDao: MonthlySavingDao
) : MonthlySavingsRepository {

    override fun getAllMonthlySavings(): Flow<List<MonthlySavingEntity>> =
        monthlySavingDao.getAllMonthlySavings()

    override suspend fun updateMonthlySaving(saving: MonthlySavingEntity) =
        monthlySavingDao.updateMonthlySaving(saving)

    override suspend fun insertMonthlySaving(saving: MonthlySavingEntity) =
        monthlySavingDao.insertMonthlySaving(saving)

    override suspend fun deleteAllMonthlySavings() =
        monthlySavingDao.deleteAllSavings()
}