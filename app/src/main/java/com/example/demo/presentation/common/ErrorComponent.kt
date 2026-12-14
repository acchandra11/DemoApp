package com.example.demo.presentation.common

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.demo.R

@Composable
fun ErrorComponent(errorMessage: String?, onRetryClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = if (errorMessage.isNullOrBlank()) {
                    stringResource(R.string.something_went_wrong)
                } else {
                    errorMessage
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    onRetryClick()
                }
            ) {
                Text(stringResource(R.string.retry))
            }
        }
    }
}