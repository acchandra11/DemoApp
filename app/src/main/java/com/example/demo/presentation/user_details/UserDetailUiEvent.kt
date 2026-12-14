package com.example.demo.presentation.user_details

sealed interface UserDetailUiEvent {
    data class FetchUserById(val userId: Int) : UserDetailUiEvent
    data object Retry : UserDetailUiEvent
}