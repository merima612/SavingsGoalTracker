package com.example.savings.model.repository.transaction

import com.example.savings.model.data.local.entity.TransactionEntity
import kotlinx.coroutines.flow.Flow

interface TransactionRepository {
    fun getTransactionsForGoal(goalId: Int): Flow<List<TransactionEntity>>
    suspend fun addTransaction(transaction: TransactionEntity)
    suspend fun updateTransaction(transaction: TransactionEntity)
    suspend fun deleteTransaction(transaction: TransactionEntity)
    suspend fun getTotalSavedForGoal(goalId: Int): Double?
}