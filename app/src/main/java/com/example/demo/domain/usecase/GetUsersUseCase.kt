package com.example.demo.domain.usecase

import com.example.demo.domain.result.AppResult
import com.example.demo.domain.model.User
import com.example.demo.domain.repository.UserRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class GetUsersUseCase @Inject constructor(
    private val repository: UserRepository
) {
    operator fun invoke(): Flow<AppResult<List<User>>> {
        return repository.getUsers()
    }
}