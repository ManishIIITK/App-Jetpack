package com.cipher.again.data.mapper

import com.cipher.again.data.local.entity.UserEntity
import com.cipher.again.data.model.UserDto

fun UserDto.toEntity(): UserEntity{
    return UserEntity(
        id = id,
        name = name,
        email = email,
        companyName = company.name
    )
}