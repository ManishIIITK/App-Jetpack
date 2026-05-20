package com.cipher.again.data.remote.api

import com.cipher.again.data.model.UserDto
import retrofit2.http.GET

interface UserApiService {

    @GET("users")
    suspend fun getUsers(): List<UserDto>
}