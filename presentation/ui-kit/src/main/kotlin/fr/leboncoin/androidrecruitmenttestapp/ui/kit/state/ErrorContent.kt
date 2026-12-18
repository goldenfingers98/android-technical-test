package fr.leboncoin.androidrecruitmenttestapp.ui.kit.state

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.theme.AlbumsTheme
import com.adevinta.spark.components.text.Text
import com.adevinta.spark.components.buttons.ButtonFilled
import com.adevinta.spark.components.buttons.Button
import com.adevinta.spark.components.buttons.Primary

@Immutable
data class ErrorContentUiState(
    val message: String,
    val retryLabel: String
)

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
                message = "Unable to load albums",
                retryLabel = "Retry"
            ),
            onRetry = {}
        )
    }
}
