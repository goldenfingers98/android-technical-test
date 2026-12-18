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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.R
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.widget.AlbumListRow
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.widget.AlbumListRowEventHandler
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.state.EmptyContent
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.state.ErrorContent
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.state.ErrorContentUiState
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.state.LoadingContent
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.theme.AlbumsTheme
import kotlinx.coroutines.flow.flowOf

@Composable
fun AlbumListContent(
    modifier: Modifier = Modifier,
    uiState: AlbumListUiState,
    eventHandler: AlbumListEventHandler
) {
    Column(modifier = modifier.fillMaxSize()) {
        AlbumFilterChips(
            selectedFilter = uiState.selectedFilter,
            onFilterSelected = eventHandler::onFilterSelected
        )

        if (uiState.syncState is AlbumListSyncState.Stale) {
            StaleBanner(onRetry = eventHandler::onRetry)
        }

        AlbumListBody(
            modifier = Modifier.weight(1f),
            uiState = uiState,
            eventHandler = eventHandler
        )
    }
}

@Composable
private fun AlbumFilterChips(
    modifier: Modifier = Modifier,
    selectedFilter: AlbumFilter,
    onFilterSelected: (AlbumFilter) -> Unit
) {
    SingleChoiceSegmentedButtonRow(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        SegmentedButton(
            selected = selectedFilter == AlbumFilter.All,
            onClick = { onFilterSelected(AlbumFilter.All) },
            shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
            label = { Text(text = stringResource(R.string.albums_filter_all)) }
        )
        SegmentedButton(
            selected = selectedFilter == AlbumFilter.Favorites,
            onClick = { onFilterSelected(AlbumFilter.Favorites) },
            shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
            label = { Text(text = stringResource(R.string.albums_filter_favorites)) }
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
                text = stringResource(R.string.albums_stale_banner),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.weight(1f)
            )
            TextButton(onClick = onRetry) {
                Text(text = stringResource(R.string.albums_retry))
            }
        }
    }
}

@Composable
private fun AlbumListBody(
    modifier: Modifier = Modifier,
    uiState: AlbumListUiState,
    eventHandler: AlbumListEventHandler
) {
    val pagedItems = uiState.albums.collectAsLazyPagingItems()
    when {
        uiState.syncState is AlbumListSyncState.Loading && pagedItems.itemCount == 0 -> {
            LoadingContent(modifier = modifier)
        }
        uiState.syncState is AlbumListSyncState.Error && pagedItems.itemCount == 0 -> {
            ErrorContent(
                modifier = modifier,
                uiState = ErrorContentUiState(
                    message = stringResource(R.string.albums_error_refresh),
                    retryLabel = stringResource(R.string.albums_retry)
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
                    if (uiState.selectedFilter == AlbumFilter.Favorites) {
                        R.string.albums_empty_favorites
                    } else {
                        R.string.albums_empty
                    }
                )
            )
        }
        else -> {
            AlbumList(
                modifier = modifier,
                pagedItems = pagedItems,
                eventHandler = eventHandler
            )
        }
    }
}

@Composable
private fun AlbumList(
    modifier: Modifier = Modifier,
    pagedItems: LazyPagingItems<AlbumListItemUi>,
    eventHandler: AlbumListEventHandler
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        items(
            count = pagedItems.itemCount,
            key = pagedItems.itemKey { it.id },
            contentType = pagedItems.itemContentType { "album" }
        ) { index ->
            val item = pagedItems[index] ?: return@items
            val rowHandler = remember(item.id, item.isFavorite, eventHandler) {
                object : AlbumListRowEventHandler {
                    override fun onClick() = eventHandler.onAlbumClick(item.id)
                    override fun onToggleFavorite() =
                        eventHandler.onToggleFavorite(item.id, !item.isFavorite)
                }
            }
            AlbumListRow(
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
        CircularProgressIndicator()
    }
}

@Preview(showBackground = true)
@Composable
private fun AlbumFilterChipsPreview() {
    AlbumsTheme {
        AlbumFilterChips(
            selectedFilter = AlbumFilter.All,
            onFilterSelected = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun StaleBannerPreview() {
    AlbumsTheme {
        StaleBanner(onRetry = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun AppendLoadingItemPreview() {
    AlbumsTheme {
        AppendLoadingItem()
    }
}

@Preview(showBackground = true)
@Composable
private fun AlbumListContentPreview() {
    val sampleItems = listOf(
        AlbumListItemUi(
            id = 1L,
            albumGroupingId = 1L,
            title = "Accusamus beatae ad facilis cum similique qui sunt",
            thumbnailUrl = "https://via.placeholder.com/150/92c952",
            isFavorite = true
        ),
        AlbumListItemUi(
            id = 2L,
            albumGroupingId = 1L,
            title = "Reprehenderit est deserunt velit ipsam",
            thumbnailUrl = "https://via.placeholder.com/150/771796",
            isFavorite = false
        )
    )
    AlbumsTheme {
        AlbumListContent(
            uiState = AlbumListUiState(
                albums = flowOf(PagingData.from(sampleItems)),
                selectedFilter = AlbumFilter.All,
                syncState = AlbumListSyncState.Idle
            ),
            eventHandler = object : AlbumListEventHandler {
                override fun onAlbumClick(albumId: Long) = Unit
                override fun onToggleFavorite(albumId: Long, isFavorite: Boolean) = Unit
                override fun onFilterSelected(filter: AlbumFilter) = Unit
                override fun onRefresh() = Unit
                override fun onRetry() = Unit
            }
        )
    }
}
