package com.example.savings.model.repository.goal

import com.example.savings.model.data.local.dao.GoalDao
import com.example.savings.model.data.local.entity.GoalEntity
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GoalRepositoryImpl @Inject constructor(
    private val goalDao: GoalDao,
    private val firestore: FirebaseFirestore
) : GoalRepository {
    private val goalsCollection = firestore.collection("goals")

    override fun getAllGoals(): Flow<List<GoalEntity>> {
        return goalDao.getAllGoals()
    }

    override suspend fun getGoalById(id: Int): GoalEntity? {
        val localGoal = goalDao.getGoalById(id)
        if (localGoal != null) return localGoal

        return try {
            val snapshot = goalsCollection.document(id.toString()).get().await()
            if (snapshot.exists()) {
                val idLong = snapshot.getLong("id") ?: 0L
                val titleStr = snapshot.getString("title") ?: ""
                val targetAmountDouble = snapshot.getDouble("targetAmount") ?: 0.0
                val currentAmountDouble = snapshot.getDouble("currentAmount") ?: 0.0
                val deadlineStr = snapshot.getString("deadline") ?: ""
                val categoryIdLong = snapshot.getLong("categoryId") ?: 0L

                GoalEntity(
                    id = idLong.toInt(),
                    title = titleStr,
                    targetAmount = targetAmountDouble,
                    currentAmount = currentAmountDouble,
                    deadline = deadlineStr,
                    categoryId = categoryIdLong.toInt()
                )
            } else null
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun addGoal(goal: GoalEntity) {
        goalDao.insertGoal(goal)

        val documentId = if (goal.id == 0) (System.currentTimeMillis() % Int.MAX_VALUE).toInt() else goal.id

        val cloudData = hashMapOf(
            "id" to documentId,
            "title" to goal.title,
            "targetAmount" to goal.targetAmount,
            "currentAmount" to goal.currentAmount,
            "deadline" to goal.deadline,
            "categoryId" to goal.categoryId
        )

        try {
            goalsCollection.document(documentId.toString()).set(cloudData).await()
        } catch (e: Exception) {
        }
    }

    override suspend fun deleteGoal(goal: GoalEntity) {
        goalDao.deleteGoal(goal)

        try {
            goalsCollection.document(goal.id.toString()).delete().await()
        } catch (e: Exception) {
            // Tiho rukovanje greškom
        }
    }

    override suspend fun updateGoal(goal: GoalEntity) {
        goalDao.updateGoal(goal)


        val cloudData = hashMapOf(
            "id" to goal.id,
            "title" to goal.title,
            "targetAmount" to goal.targetAmount,
            "currentAmount" to goal.currentAmount,
            "deadline" to goal.deadline,
            "categoryId" to goal.categoryId
        )

        try {
            goalsCollection.document(goal.id.toString()).set(cloudData).await()
        } catch (e: Exception) {
            // Tiho rukovanje greškom
        }
    }

    override suspend fun getTotalGoalsCount(): Int {
        return goalDao.getTotalGoalsCount()
    }
}