package com.example.demo.presentation.user_details

import com.example.demo.domain.model.User

data class UserDetailUiState (
    val user: User? = null,
    val isLoading: Boolean = true,
    val error: String? = null
)