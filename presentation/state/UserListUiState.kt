package com.cipher.again.presentation.state

import com.cipher.again.domain.model.User

data class UserListUiState(
    val isLoading: Boolean = false,
    val users : List<User> = emptyList(),
    val error: String? = null
)