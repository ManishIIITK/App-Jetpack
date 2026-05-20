package com.cipher.again.data.repository

import com.cipher.again.data.local.datasource.LocalDataSource
import com.cipher.again.data.mapper.toEntity
import com.cipher.again.data.remote.datasource.RemoteDataSource
import com.cipher.again.domain.model.User
import com.cipher.again.domain.model.toDomain
import com.cipher.again.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val remoteDataSource: RemoteDataSource,
    private val localDataSource: LocalDataSource
): UserRepository{
    override fun getUsers(): Flow<List<User>> {
        return localDataSource.getUsers().map {
            users -> users.map {
                entity -> entity.toDomain()
            }
        }
    }

    override suspend fun refreshUsers() {
        val remoteUsers =  remoteDataSource.getUsers()
        localDataSource.insertUsers(
            remoteUsers.map{
                    userDto -> userDto.toEntity()
            }
        )
    }


}