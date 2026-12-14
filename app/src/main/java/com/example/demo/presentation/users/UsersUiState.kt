package com.example.demo.presentation.users

import com.example.demo.domain.model.User

data class UsersUiState(
    val isLoading: Boolean = false,
    val users: List<User> = emptyList(),
    val error: String? = null
)
