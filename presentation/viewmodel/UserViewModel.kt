package com.cipher.again.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cipher.again.domain.usecase.GetUserUseCase
import com.cipher.again.domain.usecase.RefreshUsersUseCase
import com.cipher.again.presentation.state.UserListUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val getUserUseCase: GetUserUseCase,
    private val refreshUsersUseCase: RefreshUsersUseCase
): ViewModel() {
    private val _uiState = MutableStateFlow(UserListUiState())
    val uiState : StateFlow<UserListUiState> = _uiState.asStateFlow()

    init {
        observeUsers()
        refreshUsers()
    }

    private fun observeUsers() {
       viewModelScope.launch {
           getUserUseCase()
               .catch {
               exception -> _uiState.update {
                   it.copy(error = exception.message)
               }
           }.collect {users ->
               _uiState.update {
                   it.copy(
                       users = users,
                       isLoading = false
                   )
               }
           }
       }
    }


    private fun refreshUsers() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true)
            }
            try {
                refreshUsersUseCase()
            }
            catch(exception: Exception) {
                _uiState.update {
                    it.copy(
                        error = exception.message,
                        isLoading = false
                    )
                }
            }

        }
    }
}