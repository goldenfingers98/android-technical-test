package fr.leboncoin.androidrecruitmenttestapp.ui.kit.state

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.theme.AlbumsTheme
import com.adevinta.spark.components.progress.CircularProgressIndicator

@Composable
fun LoadingContent(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(progress = { 0.5f })
    }
}

@Preview(showBackground = true)
@Composable
private fun LoadingContentPreview() {
    AlbumsTheme {
        LoadingContent()
    }
}
