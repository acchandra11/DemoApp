package com.example.demo.presentation.user_details

import com.example.demo.MainDispatcherRule
import com.example.demo.domain.model.User
import com.example.demo.domain.result.AppResult
import com.example.demo.domain.usecase.GetUserByIdUseCase
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class UserDetailViewModelTest {

    private lateinit var getUserByIdUseCase: GetUserByIdUseCase
    private lateinit var viewModel: UserDetailViewModel

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Before
    fun setup() {
        getUserByIdUseCase = mockk()
    }

    @Test
    fun `initial state should have default values`() {
        // Arrange
        viewModel = UserDetailViewModel(getUserByIdUseCase)

        // Assert
        assertEquals(
            UserDetailUiState(),
            viewModel.uiState.value
        )
    }

    @Test
    fun `fetchUserById should update uiState on success`() = runTest {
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

        every {
            getUserByIdUseCase(userId)
        } returns flowOf(AppResult.Success(user))

        // Act
        viewModel = UserDetailViewModel(getUserByIdUseCase)

        viewModel.onEvent(
            UserDetailUiEvent.FetchUserById(userId)
        )

        advanceUntilIdle()

        // Assert
        val state = viewModel.uiState.value

        assertFalse(state.isLoading)
        assertEquals(user, state.user)
        assertNull(state.error)

        verify(exactly = 1) {
            getUserByIdUseCase(userId)
        }
    }

    @Test
    fun `fetchUserById should update uiState on error`() = runTest {
        // Arrange
        val userId = 1
        val errorMessage = "User not found"

        every {
            getUserByIdUseCase(userId)
        } returns flowOf(AppResult.Error(errorMessage))

        // Act
        viewModel = UserDetailViewModel(getUserByIdUseCase)

        viewModel.onEvent(
            UserDetailUiEvent.FetchUserById(userId)
        )

        advanceUntilIdle()

        // Assert
        val state = viewModel.uiState.value

        assertFalse(state.isLoading)
        assertNull(state.user)
        assertEquals(errorMessage, state.error)
    }

    @Test
    fun `retry should fetch previously requested user again`() = runTest {
        // Arrange
        val userId = 10

        val user = User(
            id = userId,
            name = "David",
            email = "david@example.com",
            phone = "9990980332",
            profileUrl = null,
            address = "15/27, Sec 44, Noida"
        )

        every {
            getUserByIdUseCase(userId)
        } returns flowOf(AppResult.Success(user))

        // Act
        viewModel = UserDetailViewModel(getUserByIdUseCase)

        viewModel.onEvent(
            UserDetailUiEvent.FetchUserById(userId)
        )

        advanceUntilIdle()

        viewModel.onEvent(UserDetailUiEvent.Retry)

        advanceUntilIdle()

        // Assert
        assertEquals(user, viewModel.uiState.value.user)

        verify(exactly = 2) {
            getUserByIdUseCase(userId)
        }
    }

    @Test
    fun `fetchUserById should fetch latest user when new id is requested`() = runTest {
        // Arrange
        val firstUserId = 1
        val secondUserId = 2

        val user = User(
            id = secondUserId,
            name = "David",
            email = "david@example.com",
            phone = "9990980332",
            profileUrl = null,
            address = "15/27, Sec 44, Noida"
        )

        every {
            getUserByIdUseCase(firstUserId)
        } returns flowOf(
            AppResult.Error("First user not found")
        )

        every {
            getUserByIdUseCase(secondUserId)
        } returns flowOf(
            AppResult.Success(user)
        )

        // Act
        viewModel = UserDetailViewModel(getUserByIdUseCase)

        viewModel.onEvent(
            UserDetailUiEvent.FetchUserById(firstUserId)
        )

        advanceUntilIdle()

        viewModel.onEvent(
            UserDetailUiEvent.FetchUserById(secondUserId)
        )

        advanceUntilIdle()

        // Assert
        val state = viewModel.uiState.value

        assertFalse(state.isLoading)
        assertEquals(user, state.user)
        assertNull(state.error)

        verify(exactly = 1) {
            getUserByIdUseCase(firstUserId)
        }

        verify(exactly = 1) {
            getUserByIdUseCase(secondUserId)
        }
    }
}
