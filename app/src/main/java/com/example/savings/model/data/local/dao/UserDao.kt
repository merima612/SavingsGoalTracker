package com.example.savings.model.data.local.dao

import androidx.room.*
import com.example.savings.model.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    @Query("SELECT * FROM user_profile WHERE id = 1 LIMIT 1")
    fun observeUser(): Flow<UserEntity?>

    @Update
    suspend fun updateUser(user: UserEntity)

    @Delete
    suspend fun deleteUser(user: UserEntity)
    @Query("SELECT * FROM user_profile WHERE email = :email AND password = :password LIMIT 1")
    suspend fun getUserByEmailAndPassword(email: String, password: String): UserEntity?
    @Query("SELECT * FROM user_profile WHERE name = :name LIMIT 1")
    suspend fun getUserByName(name: String): UserEntity?
}