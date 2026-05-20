package com.cipher.again.domain.repository

import com.cipher.again.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository{
    fun getUsers(): Flow<List<User>>
    suspend fun refreshUsers()
}