/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemContentType
import androidx.paging.compose.itemKey
import com.adevinta.spark.components.buttons.Button
import com.adevinta.spark.components.buttons.Ghost
import com.adevinta.spark.components.progress.CircularProgressIndicator
import com.adevinta.spark.components.surface.Surface
import com.adevinta.spark.components.text.Text
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.R
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.widget.TrackListRow
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.widget.TrackListRowEventHandler
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.state.EmptyContent
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.state.ErrorContent
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.state.ErrorContentUiState
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.state.LoadingContent
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.theme.AlbumsTheme
import kotlinx.coroutines.flow.flowOf

/**
 * Renders the catalog filter, synchronization feedback, and paged items without owning screen state.
 * @param uiState Immutable list state and paging flow.
 * @param eventHandler Receives filter, refresh, retry, and item actions.
 */
@Composable
fun TrackListContent(
    modifier: Modifier = Modifier,
    uiState: TrackListUiState,
    eventHandler: TrackListEventHandler
) {
    Column(modifier = modifier.fillMaxSize()) {
        TrackListFilterChips(
            selectedFilter = uiState.selectedFilter,
            onFilterSelected = eventHandler::onFilterSelected
        )

        if (uiState.syncState is TrackListSyncState.Stale) {
            StaleBanner(onRetry = eventHandler::onRetry)
        }

        TrackListBody(
            modifier = Modifier.weight(1f),
            uiState = uiState,
            eventHandler = eventHandler
        )
    }
}

@Composable
private fun TrackListFilterChips(
    modifier: Modifier = Modifier,
    selectedFilter: TrackListFilter,
    onFilterSelected: (TrackListFilter) -> Unit
) {
    SingleChoiceSegmentedButtonRow(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        SegmentedButton(
            selected = selectedFilter == TrackListFilter.All,
            onClick = { onFilterSelected(TrackListFilter.All) },
            shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
            label = { Text(text = stringResource(R.string.tracks_filter_all)) }
        )
        SegmentedButton(
            selected = selectedFilter == TrackListFilter.Favorites,
            onClick = { onFilterSelected(TrackListFilter.Favorites) },
            shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
            label = { Text(text = stringResource(R.string.tracks_filter_favorites)) }
        )
    }
}

@Composable
private fun StaleBanner(
    modifier: Modifier = Modifier,
    onRetry: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.secondaryContainer,
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(R.string.tracks_stale_banner),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.weight(1f)
            )
            Button.Ghost(onClick = onRetry) {
                Text(text = stringResource(R.string.tracks_retry))
            }
        }
    }
}

@Composable
private fun TrackListBody(
    modifier: Modifier = Modifier,
    uiState: TrackListUiState,
    eventHandler: TrackListEventHandler
) {
    val pagedItems = uiState.tracks.collectAsLazyPagingItems()
    val listState = rememberLazyListState()
    when {
        uiState.syncState is TrackListSyncState.Loading && pagedItems.itemCount == 0 -> {
            LoadingContent(modifier = modifier)
        }

        uiState.syncState is TrackListSyncState.Error && pagedItems.itemCount == 0 -> {
            ErrorContent(
                modifier = modifier,
                uiState = ErrorContentUiState(
                    message = stringResource(R.string.tracks_error_refresh),
                    retryLabel = stringResource(R.string.tracks_retry)
                ),
                onRetry = eventHandler::onRetry
            )
        }

        pagedItems.loadState.refresh is LoadState.Loading && pagedItems.itemCount == 0 -> {
            LoadingContent(modifier = modifier)
        }

        pagedItems.itemCount == 0 -> {
            EmptyContent(
                modifier = modifier,
                message = stringResource(
                    if (uiState.selectedFilter == TrackListFilter.Favorites) {
                        R.string.tracks_empty_favorites
                    } else {
                        R.string.tracks_empty
                    }
                )
            )
        }

        else -> {
            TrackList(
                modifier = modifier,
                listState = listState,
                pagedItems = pagedItems,
                eventHandler = eventHandler
            )
        }
    }
}

@Composable
private fun TrackList(
    modifier: Modifier = Modifier,
    listState: LazyListState,
    pagedItems: LazyPagingItems<TrackListItemUi>,
    eventHandler: TrackListEventHandler
) {
    LazyColumn(
        modifier = modifier,
        state = listState,
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        items(
            count = pagedItems.itemCount,
            key = pagedItems.itemKey { it.id },
            contentType = pagedItems.itemContentType { "track" }
        ) { index ->
            val item = pagedItems[index] ?: return@items
            val rowHandler = remember(item.id, item.isFavorite, eventHandler) {
                object : TrackListRowEventHandler {
                    override fun onClick() = eventHandler.onTrackClick(item.id)
                    override fun onToggleFavorite() =
                        eventHandler.onToggleFavorite(item.id, !item.isFavorite)
                }
            }
            TrackListRow(
                uiState = item,
                eventHandler = rowHandler
            )
        }

        if (pagedItems.loadState.append is LoadState.Loading) {
            item(key = "append_loading", contentType = "append_loading") {
                AppendLoadingItem()
            }
        }
    }
}

@Composable
private fun AppendLoadingItem(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(progress = { 0.5f })
    }
}

@Preview(showBackground = true)
@Composable
private fun TrackListContentPreview() {
    val sampleItems = listOf(
        TrackListItemUi(
            id = 1L,
            idLabel = "1",
            albumId = "1",
            title = "Accusamus beatae ad facilis cum similique qui sunt",
            thumbnailUrl = "https://via.placeholder.com/150/92c952",
            isFavorite = true
        ),
        TrackListItemUi(
            id = 2L,
            idLabel = "2",
            albumId = "1",
            title = "Reprehenderit est deserunt velit ipsam",
            thumbnailUrl = "https://via.placeholder.com/150/771796",
            isFavorite = false
        )
    )
    AlbumsTheme {
        TrackListContent(
            uiState = TrackListUiState(
                tracks = flowOf(PagingData.from(sampleItems)),
                selectedFilter = TrackListFilter.All,
                syncState = TrackListSyncState.Idle
            ),
            eventHandler = object : TrackListEventHandler {
                override fun onTrackClick(trackId: Long) = Unit
                override fun onToggleFavorite(trackId: Long, isFavorite: Boolean) = Unit
                override fun onFilterSelected(filter: TrackListFilter) = Unit
                override fun onRefresh() = Unit
                override fun onRetry() = Unit
            }
        )
    }
}
