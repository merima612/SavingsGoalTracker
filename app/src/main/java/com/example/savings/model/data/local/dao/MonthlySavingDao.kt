package com.example.savings.model.data.local.dao

import androidx.room.*
import com.example.savings.model.data.local.entity.MonthlySavingEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MonthlySavingDao {
    @Query("SELECT * FROM monthly_savings ORDER BY id ASC")
    fun getAllMonthlySavings(): Flow<List<MonthlySavingEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMonthlySaving(saving: MonthlySavingEntity)

    @Update
    suspend fun updateMonthlySaving(saving: MonthlySavingEntity)

    @Query("DELETE FROM monthly_savings")
    suspend fun deleteAllSavings()
}