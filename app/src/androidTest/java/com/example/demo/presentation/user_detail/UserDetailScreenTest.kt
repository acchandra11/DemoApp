package com.example.demo.presentation.user_detail

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.demo.domain.model.User
import com.example.demo.presentation.theme.DemoTheme
import com.example.demo.presentation.user_details.UserDetailContent
import com.example.demo.presentation.user_details.UserDetailUiState
import junit.framework.TestCase.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class UserDetailScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val user = User(
        id = 1,
        name = "John",
        email = "john@example.com",
        phone = "1234567890",
        profileUrl = null,
        address = "15/27, Sec 44, Noida"
    )

    @Test
    fun userDetailScreen_displaysUserDetails() {
        composeRule.setContent {
            DemoTheme {
                UserDetailContent(
                    state = UserDetailUiState(
                        user = user,
                        isLoading = false
                    ),
                    onRetry = {}
                )
            }
        }

        composeRule.onNodeWithText("Emp. Id: 1")
            .assertIsDisplayed()

        composeRule.onNodeWithText("Name : John")
            .assertIsDisplayed()

        composeRule.onNodeWithText("john@example.com")
            .assertIsDisplayed()

        composeRule.onNodeWithText("1234567890")
            .assertIsDisplayed()

        composeRule.onNodeWithText("15/27, Sec 44, Noida")
            .assertIsDisplayed()
    }

    @Test
    fun userDetailScreen_displaysLoadingIndicator() {
        composeRule.setContent {
            DemoTheme {
                UserDetailContent(
                    state = UserDetailUiState(
                        isLoading = true
                    ),
                    onRetry = {}
                )
            }
        }

        composeRule.onNodeWithTag("loading_indicator")
            .assertExists()
            .assertIsDisplayed()
    }

    @Test
    fun userDetailScreen_displaysErrorMessage() {
        composeRule.setContent {
            DemoTheme {
                UserDetailContent(
                    state = UserDetailUiState(
                        isLoading = false,
                        error = "Something went wrong"
                    ),
                    onRetry = {}
                )
            }
        }

        composeRule.onNodeWithText("Something went wrong")
            .assertIsDisplayed()
    }

    @Test
    fun userDetailScreen_retryButtonInvokesCallback() {
        var retryCalled = false

        composeRule.setContent {
            DemoTheme {
                UserDetailContent(
                    state = UserDetailUiState(
                        isLoading = false,
                        error = "Something went wrong"
                    ),
                    onRetry = {
                        retryCalled = true
                    }
                )
            }
        }

        composeRule.onNodeWithText("Retry")
            .performClick()

        assertTrue(retryCalled)
    }

    @Test
    fun userDetailScreen_displaysEmptyState() {
        composeRule.setContent {
            DemoTheme {
                UserDetailContent(
                    state = UserDetailUiState(
                        isLoading = false,
                        user = null,
                        error = null
                    ),
                    onRetry = {}
                )
            }
        }

        composeRule.onNodeWithText(
            "User details not found"
        ).assertIsDisplayed()
    }
}

