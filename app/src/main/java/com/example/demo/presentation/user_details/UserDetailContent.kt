package com.example.demo.presentation.user_details

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.demo.R
import com.example.demo.presentation.common.ErrorComponent
import com.example.demo.presentation.common.LoadingIndicator
import com.example.demo.presentation.common.ProfileComponent

@Composable
fun UserDetailContent(state: UserDetailUiState, onRetry: () -> Unit, modifier: Modifier = Modifier) {

    Box(
        modifier = modifier
    ) {

        when {

            state.isLoading -> {
                // handle loading
                LoadingIndicator()
            }

            state.error != null -> {
                ErrorComponent(errorMessage = state.error, onRetryClick = onRetry)
            }

            state.user != null -> {
                val user = state.user
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Spacer(modifier = Modifier.height(24.dp))

                    // profile image
                    ProfileComponent(
                        profileUrl = user.profileUrl,
                        userName = user.name,
                        size = 200.dp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Emp. Id: ${user.id}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Name : ${user.name}",
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    HorizontalDivider()

                    UserInfoItem(
                        icon = Icons.Default.Email,
                        value = user.email
                    )

                    UserInfoItem(
                        icon = Icons.Default.Phone,
                        value = user.phone
                    )

                    UserInfoItem(
                        icon = Icons.Default.Home,
                        value = user.address
                    )
                }
            }

            else -> {
                Text(
                    stringResource(R.string.user_details_not_found),
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}

@Composable
fun UserInfoItem(
    icon: ImageVector,
    value: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}