package com.example.savings.model.repository.user

import com.example.savings.model.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUser(): Flow<UserEntity?>
    suspend fun insertUser(user: UserEntity)
    suspend fun updateUser(user: UserEntity)
    suspend fun deleteUser(user: UserEntity)
    suspend fun getUserByEmailAndPassword(email: String, password: String): UserEntity?
    suspend fun getUserByName(name: String): UserEntity?
    suspend fun signUp(email: String, password: String): Result<Unit>
    suspend fun signIn(email: String, password: String): Result<Unit>
    fun signOut()
    fun isUserLoggedIn(): Boolean
    fun getCurrentUserEmail(): String?
}