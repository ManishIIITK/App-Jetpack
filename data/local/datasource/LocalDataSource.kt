package com.cipher.again.data.local.datasource

import com.cipher.again.data.local.dao.UserDao
import com.cipher.again.data.local.entity.UserEntity
import com.cipher.again.domain.model.User
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LocalDataSource @Inject constructor(private val userDao: UserDao){
    fun getUsers() : Flow<List<UserEntity>>{
        return userDao.getUsers()
    }

    suspend fun insertUsers(users: List<UserEntity>){
        userDao.insertUsers(users)
    }
}