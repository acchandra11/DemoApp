package com.example.demo.domain.usecase

import com.example.demo.domain.model.User
import com.example.demo.domain.repository.UserRepository
import com.example.demo.domain.result.AppResult
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class GetUserByIdUseCaseTest {

    private lateinit var repository: UserRepository
    private lateinit var getUserByIdUseCase: GetUserByIdUseCase

    @Before
    fun setup() {
        repository = mockk()
        getUserByIdUseCase = GetUserByIdUseCase(repository)
    }

    @Test
    fun `invoke should return user when repository returns success`() = runTest {
        // Arrange
        val userId = 1

        val user = User(
            id = userId,
            name = "John",
            email = "john@example.com",
            phone = "9990980332",
            profileUrl = null,
            address = "15/27, Sec 44, Noida"
        )

        val expectedResult = AppResult.Success(user)

        every {
            repository.getUserById(userId)
        } returns flowOf(expectedResult)

        // Act
        val result = getUserByIdUseCase(userId).first()

        // Assert
        assertEquals(expectedResult, result)

        verify(exactly = 1) {
            repository.getUserById(userId)
        }
    }

    @Test
    fun `invoke should return error when repository returns error`() = runTest {
        // Arrange
        val userId = 1

        val expectedResult = AppResult.Error(
            message = "User not found"
        )

        every {
            repository.getUserById(userId)
        } returns flowOf(expectedResult)

        // Act
        val result = getUserByIdUseCase(userId).first()

        // Assert
        assertEquals(expectedResult, result)

        verify(exactly = 1) {
            repository.getUserById(userId)
        }
    }

    @Test
    fun `invoke should pass correct userId to repository`() = runTest {
        // Arrange
        val userId = 10

        every {
            repository.getUserById(any())
        } returns flowOf(
            AppResult.Success(
                User(
                    id = userId,
                    name = "David",
                    email = "david@example.com",
                    phone = "9990980332",
                    profileUrl = null,
                    address = "15/27, Sec 44, Noida"
                )
            )
        )

        // Act
        getUserByIdUseCase(userId).first()

        // Assert
        verify(exactly = 1) {
            repository.getUserById(10)
        }
    }
}