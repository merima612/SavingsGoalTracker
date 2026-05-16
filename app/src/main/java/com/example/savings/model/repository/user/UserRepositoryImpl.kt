package com.example.savings.model.repository.user

import com.example.savings.model.data.local.dao.UserDao
import com.example.savings.model.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val userDao: UserDao
) : UserRepository {
    override fun getUser(): Flow<UserEntity?> = userDao.observeUser()
    override suspend fun insertUser(user: UserEntity) = userDao.insertUser(user)
    override suspend fun updateUser(user: UserEntity) = userDao.updateUser(user)
    override suspend fun deleteUser(user: UserEntity) = userDao.deleteUser(user)
    override suspend fun getUserByEmailAndPassword(email: String, password: String): UserEntity? =
        userDao.getUserByEmailAndPassword(email, password)
    override suspend fun getUserByName(name: String): UserEntity? = userDao.getUserByName(name)
}