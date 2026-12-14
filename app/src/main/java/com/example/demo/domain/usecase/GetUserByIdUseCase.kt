package com.example.demo.domain.usecase

import com.example.demo.domain.result.AppResult
import com.example.demo.domain.model.User
import com.example.demo.domain.repository.UserRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class GetUserByIdUseCase @Inject constructor(
    private val repository: UserRepository
) {
    operator fun invoke(
        userId: Int
    ): Flow<AppResult<User>> {
        return repository.getUserById(userId)
    }
}