package com.example.savings.model.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.savings.model.data.local.dao.*
import com.example.savings.model.data.local.entity.*

@Database(
    entities = [
        UserEntity::class,
        GoalEntity::class,
        TransactionEntity::class,
        CategoryEntity::class,
        MonthlySavingEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun goalDao(): GoalDao
    abstract fun transactionDao(): TransactionDao
    abstract fun categoryDao(): CategoryDao
    abstract fun monthlySavingDao(): MonthlySavingDao
}