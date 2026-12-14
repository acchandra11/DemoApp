package com.example.demo.domain.usecase

import com.example.demo.domain.model.User
import com.example.demo.domain.repository.UserRepository
import com.example.demo.domain.result.AppResult
import io.mockk.verify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class GetUsersUseCaseTest {

    private lateinit var repository: UserRepository
    private lateinit var getUsersUseCase: GetUsersUseCase

    @Before
    fun setup() {
        repository = mockk()
        getUsersUseCase = GetUsersUseCase(repository)
    }

    @Test
    fun `invoke should return success result when repository returns users`() = runTest {
        // Arrange
        val users = listOf(
            User(
                id = 1,
                name = "John",
                email = "john@example.com",
                phone = "9990980332",
                profileUrl = null,
                address = "15/27, Sec 44, Noida"
            ),

            User(
                id = 2,
                name = "David",
                email = "david@example.com",
                phone = "9990980332",
                profileUrl = null,
                address = "15/27, Sec 44, Noida"
            )
        )

        val expectedResult = AppResult.Success(users)

        every {
            repository.getUsers()
        } returns flowOf(expectedResult)

        // Act
        val result = getUsersUseCase().first()

        // Assert
        assertEquals(expectedResult, result)

        verify(exactly = 1) {
            repository.getUsers()
        }
    }

    @Test
    fun `invoke should return error result when repository returns error`() = runTest {
        // Arrange
        val expectedResult = AppResult.Error(
            message = "Something went wrong"
        )

        every {
            repository.getUsers()
        } returns flowOf(expectedResult)

        // Act
        val result = getUsersUseCase().first()

        // Assert
        assertEquals(expectedResult, result)

        verify(exactly = 1) {
            repository.getUsers()
        }
    }
}