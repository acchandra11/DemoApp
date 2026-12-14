package com.example.demo.data.repository

import com.example.demo.data.core.safeApiCall
import com.example.demo.data.mapper.toDomain
import com.example.demo.data.remote.api.UserApiService
import com.example.demo.domain.result.AppResult
import com.example.demo.domain.model.User
import com.example.demo.domain.repository.UserRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class UserRepositoryImpl @Inject constructor(
    private val api: UserApiService
) : UserRepository {

    override fun getUsers(): Flow<AppResult<List<User>>> = flow {
        val result = safeApiCall {
            api.getUsers().map { it.toDomain() }
        }
        emit(result)
    }

    override fun getUserById(userId: Int): Flow<AppResult<User>> = flow {
        val result = safeApiCall {
            api.getUserById(userId).toDomain()
        }
        emit(result)
    }
}