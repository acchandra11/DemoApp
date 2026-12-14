package com.example.demo.presentation.users

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.demo.domain.model.User
import com.example.demo.presentation.theme.DemoTheme
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class UsersScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun usersScreen_displaysUsersSuccessfully() {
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

        composeRule.setContent {
            DemoTheme {
                UsersScreenContent(
                    state = UsersUiState(
                        users = users
                    ),
                    onRetry = {},
                    onUserClick = {}
                )
            }
        }

        composeRule.onNodeWithText("John")
            .assertIsDisplayed()

        composeRule.onNodeWithText("David")
            .assertIsDisplayed()
    }

    @Test
    fun usersScreen_displaysLoadingIndicator() {
        composeRule.setContent {
            DemoTheme {
                UsersScreenContent(
                    state = UsersUiState(
                        isLoading = true
                    ),
                    onRetry = {},
                    onUserClick = {}
                )
            }
        }

        composeRule.onNodeWithTag("loading_indicator")
            .assertIsDisplayed()
    }

    @Test
    fun usersScreen_displaysErrorMessage() {
        composeRule.setContent {
            DemoTheme {
                UsersScreenContent(
                    state = UsersUiState(
                        error = "Something went wrong"
                    ),
                    onRetry = {},
                    onUserClick = {}
                )
            }
        }

        composeRule.onNodeWithText("Something went wrong")
            .assertIsDisplayed()
    }

    @Test
    fun usersScreen_retryButtonInvokesCallback() {
        var retryCalled = false

        composeRule.setContent {
            DemoTheme {
                UsersScreenContent(
                    state = UsersUiState(
                        error = "Something went wrong"
                    ),
                    onRetry = {
                        retryCalled = true
                    },
                    onUserClick = {}
                )
            }
        }

        composeRule.onNodeWithText("Retry")
            .performClick()

        assertTrue(retryCalled)
    }

    @Test
    fun usersScreen_displaysEmptyMessage() {
        composeRule.setContent {
            DemoTheme {
                UsersScreenContent(
                    state = UsersUiState(),
                    onRetry = {},
                    onUserClick = {}
                )
            }
        }

        composeRule.onNodeWithText(
            "No users found"
        ).assertIsDisplayed()
    }

    @Test
    fun usersScreen_userClickInvokesCorrectUserId() {
        var selectedUserId = -1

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

        composeRule.setContent {
            DemoTheme {
                UsersScreenContent(
                    state = UsersUiState(
                        users = users
                    ),
                    onRetry = {},
                    onUserClick = {
                        selectedUserId = it
                    }
                )
            }
        }

        composeRule.onNodeWithText("John")
            .performClick()

        assertEquals(1, selectedUserId)
    }
}