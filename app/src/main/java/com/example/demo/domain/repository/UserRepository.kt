package com.example.demo.domain.repository

import com.example.demo.domain.result.AppResult
import com.example.demo.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUsers(): Flow<AppResult<List<User>>>

    fun getUserById(userId: Int): Flow<AppResult<User>>
}