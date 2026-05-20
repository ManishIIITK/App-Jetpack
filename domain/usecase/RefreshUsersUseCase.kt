package com.cipher.again.domain.usecase

import com.cipher.again.domain.repository.UserRepository
import javax.inject.Inject

class RefreshUsersUseCase @Inject constructor(
   private val repository: UserRepository
){
    suspend operator fun invoke(){
        repository.refreshUsers()
    }
}