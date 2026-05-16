package com.example.savings.model.repository.goal

import com.example.savings.model.data.local.entity.*
import kotlinx.coroutines.flow.Flow

interface GoalRepository {
    fun getAllGoals(): Flow<List<GoalEntity>>
    suspend fun getGoalById(id: Int): GoalEntity?
    suspend fun addGoal(goal: GoalEntity)
    suspend fun deleteGoal(goal: GoalEntity)
    suspend fun updateGoal(goal: GoalEntity)
    suspend fun getTotalGoalsCount(): Int

}