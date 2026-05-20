package com.cipher.again.domain.usecase

import com.cipher.again.domain.model.User
import com.cipher.again.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUserUseCase @Inject constructor(private val repository: UserRepository){
    operator fun invoke(): Flow<List<User>>{
        return repository.getUsers()
    }
}