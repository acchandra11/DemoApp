package com.example.demo.presentation.users

import com.example.demo.MainDispatcherRule
import com.example.demo.domain.model.User
import com.example.demo.domain.result.AppResult
import com.example.demo.domain.usecase.GetUsersUseCase
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class UsersViewModelTest {

    private lateinit var getUsersUseCase: GetUsersUseCase
    private lateinit var viewModel: UsersViewModel

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Before
    fun setup() {
        getUsersUseCase = mockk()
    }

    @Test
    fun `initial state should have default values`() = runTest {
        // Arrange
        every {
            getUsersUseCase()
        } returns emptyFlow()

        // Act
        viewModel = UsersViewModel(getUsersUseCase)

        // Assert
        assertEquals(UsersUiState(), viewModel.uiState.value)
    }

    @Test
    fun `fetchUsers should update uiState with users on success`() = runTest(mainDispatcherRule.dispatcher.scheduler) {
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

        every {
            getUsersUseCase()
        } returns flowOf(AppResult.Success(users))

        // Act
        viewModel = UsersViewModel(getUsersUseCase)
        advanceUntilIdle()

        // Assert
        val state = viewModel.uiState.value

        assertFalse(state.isLoading)
        assertEquals(users, state.users)
        assertNull(state.error)

        verify(exactly = 1) {
            getUsersUseCase()
        }
    }

    @Test
    fun `fetchUsers should update uiState with error on failure`() = runTest {
        // Arrange
        val errorMessage = "Something went wrong"

        every {
            getUsersUseCase()
        } returns flowOf(AppResult.Error(errorMessage))

        // Act
        viewModel = UsersViewModel(getUsersUseCase)
        advanceUntilIdle()

        // Assert
        val state = viewModel.uiState.value

        assertFalse(state.isLoading)
        assertTrue(state.users.isEmpty())
        assertEquals(errorMessage, state.error)
    }

    @Test
    fun `onEvent Retry should fetch users again`() = runTest {
        // Arrange
        val users = listOf(
            User(
                id = 1,
                name = "John",
                email = "john@example.com",
                phone = "9990980332",
                profileUrl = null,
                address = "15/27, Sec 44, Noida"
            )
        )

        every {
            getUsersUseCase()
        } returns flowOf(AppResult.Success(users))

        // Act
        viewModel = UsersViewModel(getUsersUseCase)
        advanceUntilIdle()

        viewModel.onEvent(UsersUiEvent.Retry)
        advanceUntilIdle()

        // Assert
        assertEquals(users, viewModel.uiState.value.users)

        verify(exactly = 2) {
            getUsersUseCase()
        }
    }
}
