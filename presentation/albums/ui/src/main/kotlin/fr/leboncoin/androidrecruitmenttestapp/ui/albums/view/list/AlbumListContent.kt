package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun AlbumListContent(
    modifier: Modifier = Modifier,
    uiState: AlbumListUiState,
    eventHandler: AlbumListEventHandler
) {
    // Full stateless list UI will be implemented in C-12
}

@Preview
@Composable
private fun AlbumListContentPreview() {
    AlbumListContent(
        uiState = AlbumListUiState(),
        eventHandler = object : AlbumListEventHandler {
            override fun onAlbumClick(albumId: Long) = Unit
            override fun onToggleFavorite(albumId: Long, isFavorite: Boolean) = Unit
            override fun onRefresh() = Unit
            override fun onRetry() = Unit
        }
    )
}
