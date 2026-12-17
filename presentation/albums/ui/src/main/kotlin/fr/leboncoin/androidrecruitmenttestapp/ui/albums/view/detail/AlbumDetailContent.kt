package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun AlbumDetailContent(
    modifier: Modifier = Modifier,
    uiState: AlbumDetailUiState,
    eventHandler: AlbumDetailEventHandler
) {
    // Full stateless detail UI will be implemented in C-12
}

@Preview
@Composable
private fun AlbumDetailContentPreview() {
    AlbumDetailContent(
        uiState = AlbumDetailUiState.Loading,
        eventHandler = object : AlbumDetailEventHandler {
            override fun onToggleFavorite(isFavorite: Boolean) = Unit
        }
    )
}
