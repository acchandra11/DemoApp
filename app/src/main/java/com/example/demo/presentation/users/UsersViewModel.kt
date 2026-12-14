package com.example.demo.presentation.users

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.demo.domain.result.AppResult
import com.example.demo.domain.usecase.GetUsersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class UsersViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(UsersUiState())
    val uiState = _uiState.asStateFlow()

    private var fetchJob: Job? = null

    init {
        fetchUsers()
    }

    fun onEvent(event: UsersUiEvent) {
        when (event) {
            UsersUiEvent.Retry -> {
                fetchUsers()
            }
        }
    }

    private fun fetchUsers() {

        fetchJob?.cancel()

        fetchJob = viewModelScope.launch {

            _uiState.update {
                it.copy(
                    isLoading = true,
                    error = null,
                    users = emptyList()
                )
            }

            getUsersUseCase().collect { result ->

                when (result) {

                    is AppResult.Success -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                users = result.data,
                                error = null
                            )
                        }
                    }

                    is AppResult.Error -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                error = result.message
                            )
                        }
                    }
                }
            }
        }
    }
}