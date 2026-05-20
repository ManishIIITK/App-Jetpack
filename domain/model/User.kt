package com.cipher.again.domain.model

import com.cipher.again.data.local.entity.UserEntity

data class User(
    val id: Int,
    val name: String,
    val email : String,
    val companyName: String
)

fun UserEntity.toDomain(): User{
    return User(
        id = id,
        name = name,
        email =email,
        companyName = companyName
    )
}