/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.ui.kit.state

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.adevinta.spark.components.buttons.Button
import com.adevinta.spark.components.buttons.Primary
import com.adevinta.spark.components.text.Text
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.theme.AlbumsTheme

/**
 * Contains the error message and retry-button label for a reusable error view.
 */
@Immutable
data class ErrorContentUiState(
    val message: String,
    val retryLabel: String
)

/**
 * Displays an error message and an action that lets the user retry.
 * @param uiState Message and retry-label content.
 * @param onRetry Called when the retry button is selected.
 */
@Composable
fun ErrorContent(
    modifier: Modifier = Modifier,
    uiState: ErrorContentUiState,
    onRetry: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
    ) {
        Text(
            text = uiState.message,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.error,
            textAlign = TextAlign.Center
        )
        Button.Primary(onClick = onRetry) {
            Text(text = uiState.retryLabel)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ErrorContentPreview() {
    AlbumsTheme {
        ErrorContent(
            uiState = ErrorContentUiState(
                message = "Unable to refresh catalog",
                retryLabel = "Retry"
            ),
            onRetry = {}
        )
    }
}
