package com.example.savings.model.repository.transaction

import com.example.savings.model.data.local.dao.TransactionDao
import com.example.savings.model.data.local.entity.TransactionEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TransactionRepositoryImpl @Inject constructor(
    private val transactionDao: TransactionDao
) : TransactionRepository {

    override fun getTransactionsForGoal(goalId: Int): Flow<List<TransactionEntity>> =
        transactionDao.getTransactionsForGoal(goalId)

    override suspend fun addTransaction(transaction: TransactionEntity) =
        transactionDao.insertTransaction(transaction)

    override suspend fun updateTransaction(transaction: TransactionEntity) =
        transactionDao.updateTransaction(transaction)

    override suspend fun deleteTransaction(transaction: TransactionEntity) =
        transactionDao.deleteTransaction(transaction)

    override suspend fun getTotalSavedForGoal(goalId: Int): Double? =
        transactionDao.getTotalSavedForGoal(goalId)
}