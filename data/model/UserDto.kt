package com.cipher.again.data.model

data class UserDto(
    val id: Int,
    val name: String,
    val email: String,
    val company: CompanyDto
)