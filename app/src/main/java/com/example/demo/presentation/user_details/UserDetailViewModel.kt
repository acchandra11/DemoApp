package com.example.demo.presentation.user_details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.demo.domain.result.AppResult
import com.example.demo.domain.usecase.GetUserByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class UserDetailViewModel @Inject constructor(
    private val getUserByIdUseCase: GetUserByIdUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(UserDetailUiState())
    val uiState = _uiState.asStateFlow()

    private var currentUserId: Int? = null
    private var fetchJob: Job? = null

    fun onEvent(event: UserDetailUiEvent) {
        when (event) {
            is UserDetailUiEvent.FetchUserById -> {
                currentUserId = event.userId
                fetchUserDetail(event.userId)
            }

            is UserDetailUiEvent.Retry -> {
                currentUserId?.let (::fetchUserDetail)
            }
        }
    }

    private fun fetchUserDetail(userId: Int) {
        fetchJob?.cancel()

        fetchJob = viewModelScope.launch {

            _uiState.update {
                it.copy(
                    isLoading = true,
                    error = null,
                    user = null
                )
            }

            getUserByIdUseCase(userId).collect { result ->

                when (result) {

                    is AppResult.Success -> {
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                user = result.data,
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
