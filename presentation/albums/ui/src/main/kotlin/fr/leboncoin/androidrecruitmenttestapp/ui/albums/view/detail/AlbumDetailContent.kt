package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.R
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.widget.AlbumDetailHeader
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.state.EmptyContent
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.state.LoadingContent
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.theme.AlbumsTheme

@Composable
fun AlbumDetailContent(
    modifier: Modifier = Modifier,
    uiState: AlbumDetailUiState,
    eventHandler: AlbumDetailEventHandler
) {
    when (uiState) {
        AlbumDetailUiState.Loading -> LoadingContent(modifier = modifier)

        AlbumDetailUiState.NotFound -> EmptyContent(
            modifier = modifier,
            message = stringResource(R.string.albums_detail_not_found)
        )

        is AlbumDetailUiState.Error -> EmptyContent(
            modifier = modifier,
            message = stringResource(R.string.albums_detail_error_load)
        )

        is AlbumDetailUiState.Content -> AlbumDetailBody(
            modifier = modifier,
            uiState = uiState,
            eventHandler = eventHandler
        )
    }
}

@Composable
private fun AlbumDetailBody(
    modifier: Modifier = Modifier,
    uiState: AlbumDetailUiState.Content,
    eventHandler: AlbumDetailEventHandler
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        AlbumDetailHeader(
            uiState = uiState.album,
            onToggleFavorite = { eventHandler.onToggleFavorite(!uiState.album.isFavorite) }
        )
        uiState.actionError?.let { error ->
            FavoriteActionError(error = error)
        }
    }
}

@Composable
private fun FavoriteActionError(
    modifier: Modifier = Modifier,
    error: AlbumDetailError
) {
    Text(
        modifier = modifier,
        text = stringResource(error.messageResource),
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.error
    )
}

@Preview(showBackground = true)
@Composable
private fun AlbumDetailContentPreview() {
    AlbumsTheme {
        AlbumDetailContent(
            uiState = AlbumDetailUiState.Content(
                album = AlbumDetailUi(
                    id = 10L,
                    albumGroupingId = 2L,
                    title = "Accusamus beatae ad facilis cum similique qui sunt",
                    imageUrl = "https://via.placeholder.com/600/92c952",
                    isFavorite = true
                )
            ),
            eventHandler = object : AlbumDetailEventHandler {
                override fun onToggleFavorite(isFavorite: Boolean) = Unit
            }
        )
    }
}
