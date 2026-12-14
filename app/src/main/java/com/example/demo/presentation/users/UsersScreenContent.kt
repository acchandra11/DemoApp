package com.example.demo.presentation.users

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demo.R
import com.example.demo.domain.model.User
import com.example.demo.presentation.common.ErrorComponent
import com.example.demo.presentation.common.LoadingIndicator
import com.example.demo.presentation.common.ProfileComponent
import com.example.demo.presentation.theme.Black

@Composable
fun UsersScreenContent(
    state: UsersUiState,
    modifier: Modifier = Modifier,
    onRetry: () -> Unit,
    onUserClick: (Int) -> Unit
) {
    Box(modifier = modifier) {
        when {
            state.isLoading -> {
                // handle loading
                LoadingIndicator()
            }

            state.error != null -> {
                // handle error
                ErrorComponent(errorMessage = state.error, onRetryClick = onRetry)
            }

            state.users.isEmpty() -> {
                Text(
                    stringResource(R.string.no_users_found),
                    modifier = Modifier.align(
                        Alignment.Center
                    )
                )
            }

            else -> {
                LazyColumn {
                    items(state.users) { user ->
                        UserListItem(user) {
                            onUserClick(user.id)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun UserListItem(user: User, onUserClick: (Int) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp)
            .clickable {
                onUserClick(user.id)
            }
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // profile image
            ProfileComponent(
                profileUrl = user.profileUrl,
                userName = user.name,
                size = 50.dp
            )

            Text(
                text = user.name,
                fontSize = 20.sp,
                color = Black
            )
        }
    }
}

@Preview
@Composable
fun UserListItemPreview() {
    val user = User(
        id = 1,
        name = "Amar",
        email = "amar@gmail.com",
        phone = "9990980332",
        profileUrl = null,
        address = ""
    )

    UserListItem(user, {})
}