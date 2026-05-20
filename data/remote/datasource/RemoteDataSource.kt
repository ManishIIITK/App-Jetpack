package com.cipher.again.data.remote.datasource

import com.cipher.again.data.model.UserDto
import com.cipher.again.data.remote.api.UserApiService
import javax.inject.Inject

class RemoteDataSource @Inject constructor(private val apiService: UserApiService){
    suspend fun getUsers() : List<UserDto>{
        return apiService.getUsers()
    }
}