package com.example.savings.model.repository.goal

import com.example.savings.model.data.local.dao.*
import com.example.savings.model.data.local.entity.*
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GoalRepositoryImpl @Inject constructor(
    private val goalDao: GoalDao
) : GoalRepository {

    override fun getAllGoals(): Flow<List<GoalEntity>> = goalDao.getAllGoals()

    override suspend fun getGoalById(id: Int): GoalEntity? = goalDao.getGoalById(id)

    override suspend fun addGoal(goal: GoalEntity) = goalDao.insertGoal(goal)

    override suspend fun deleteGoal(goal: GoalEntity) = goalDao.deleteGoal(goal)

    override suspend fun updateGoal(goal: GoalEntity) = goalDao.updateGoal(goal)

    override suspend fun getTotalGoalsCount(): Int = goalDao.getTotalGoalsCount()

}