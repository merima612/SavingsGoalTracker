package com.example.savings.model.di

import android.content.Context
import androidx.room.Room
import com.example.savings.model.data.local.db.AppDatabase
import com.example.savings.model.data.local.dao.*
import com.example.savings.model.repository.goal.GoalRepository
import com.example.savings.model.repository.goal.GoalRepositoryImpl
import com.example.savings.model.repository.user.UserRepository
import com.example.savings.model.repository.user.UserRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DatabaseModule {

    @Binds
    @Singleton
    abstract fun bindGoalRepository(
        goalRepositoryImpl: GoalRepositoryImpl
    ): GoalRepository

    @Binds
    @Singleton
    abstract fun bindUserRepository(
        userRepositoryImpl: UserRepositoryImpl
    ): UserRepository

    companion object {
        @Provides
        @Singleton
        fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
            return Room.databaseBuilder(
                context,
                AppDatabase::class.java,
                "savings_database"
            ).build()
        }

        @Provides
        fun provideUserDao(db: AppDatabase): UserDao = db.userDao()

        @Provides
        fun provideGoalDao(db: AppDatabase): GoalDao = db.goalDao()

        @Provides
        fun provideTransactionDao(db: AppDatabase): TransactionDao = db.transactionDao()

        @Provides
        fun provideCategoryDao(db: AppDatabase): CategoryDao = db.categoryDao()

        @Provides
        fun provideMonthlySavingDao(db: AppDatabase): MonthlySavingDao = db.monthlySavingDao()
    }
}