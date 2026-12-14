package com.example.demo.presentation.users

sealed interface UsersUiEvent {
    data object Retry : UsersUiEvent
}