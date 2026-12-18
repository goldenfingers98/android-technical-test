/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.adevinta.spark.components.text.Text
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.R
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.widget.TrackDetailHeader
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.state.EmptyContent
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.state.LoadingContent
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.theme.AlbumsTheme

/**
 * Renders loading, missing, error, or album-item detail content without owning screen state.
 * @param uiState Current detail state.
 * @param eventHandler Receives user actions from the detail view.
 */
@Composable
fun TrackDetailContent(
    modifier: Modifier = Modifier,
    uiState: TrackDetailUiState,
    eventHandler: TrackDetailEventHandler
) {
    when (uiState) {
        TrackDetailUiState.Loading -> LoadingContent(modifier = modifier)
        TrackDetailUiState.NotFound -> EmptyContent(
            modifier = modifier,
            message = stringResource(R.string.tracks_detail_not_found)
        )
        is TrackDetailUiState.Error -> EmptyContent(
            modifier = modifier,
            message = stringResource(R.string.tracks_detail_error_load)
        )
        is TrackDetailUiState.Content -> {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TrackDetailHeader(
                    uiState = uiState.track,
                    onToggleFavorite = { eventHandler.onToggleFavorite(!uiState.track.isFavorite) }
                )
                if (uiState.actionError == TrackDetailError.FavoriteUpdateFailed) {
                    Text(
                        text = stringResource(R.string.tracks_error_favorite),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TrackDetailContentPreview() {
    AlbumsTheme {
        TrackDetailContent(
            uiState = TrackDetailUiState.Content(
                track = TrackDetailUi(
                    id = "10",
                    albumId = "2",
                    title = "Accusamus beatae ad facilis cum similique qui sunt",
                    imageUrl = "https://via.placeholder.com/600/92c952",
                    isFavorite = true
                )
            ),
            eventHandler = object : TrackDetailEventHandler {
                override fun onToggleFavorite(isFavorite: Boolean) = Unit
            }
        )
    }
}
