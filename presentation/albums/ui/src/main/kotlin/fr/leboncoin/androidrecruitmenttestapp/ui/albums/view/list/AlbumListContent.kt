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
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.collectAsLazyPagingItems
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
    var favoritesOnly by rememberSaveable { mutableStateOf(false) }
    val pagedItems = uiState.albums.collectAsLazyPagingItems()

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = !favoritesOnly,
                onClick = { favoritesOnly = false },
                label = { Text(text = stringResource(R.string.albums_filter_all)) }
            )
            FilterChip(
                selected = favoritesOnly,
                onClick = { favoritesOnly = true },
                label = { Text(text = stringResource(R.string.albums_filter_favorites)) }
            )
        }

        if (uiState.syncState is AlbumListSyncState.Stale) {
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer,
                modifier = Modifier.fillMaxWidth()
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
                    TextButton(onClick = eventHandler::onRetry) {
                        Text(text = stringResource(R.string.albums_retry))
                    }
                }
            }
        }

        when {
            uiState.syncState is AlbumListSyncState.Loading && pagedItems.itemCount == 0 -> {
                LoadingContent(modifier = Modifier.weight(1f))
            }
            uiState.syncState is AlbumListSyncState.Error && pagedItems.itemCount == 0 -> {
                ErrorContent(
                    modifier = Modifier.weight(1f),
                    uiState = ErrorContentUiState(
                        message = stringResource(R.string.albums_error_refresh),
                        retryLabel = stringResource(R.string.albums_retry)
                    ),
                    onRetry = eventHandler::onRetry
                )
            }
            pagedItems.loadState.refresh is LoadState.Loading && pagedItems.itemCount == 0 -> {
                LoadingContent(modifier = Modifier.weight(1f))
            }
            pagedItems.itemCount == 0 -> {
                EmptyContent(
                    modifier = Modifier.weight(1f),
                    message = stringResource(
                        if (favoritesOnly) R.string.albums_empty_favorites else R.string.albums_empty
                    )
                )
            }
            else -> {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    items(
                        count = pagedItems.itemCount,
                        key = { index -> pagedItems.peek(index)?.id ?: index }
                    ) { index ->
                        val item = pagedItems[index] ?: return@items
                        if (!favoritesOnly || item.isFavorite) {
                            AlbumListRow(
                                uiState = item,
                                eventHandler = object : AlbumListRowEventHandler {
                                    override fun onClick() = eventHandler.onAlbumClick(item.id)
                                    override fun onToggleFavorite() =
                                        eventHandler.onToggleFavorite(item.id, !item.isFavorite)
                                }
                            )
                        }
                    }

                    if (pagedItems.loadState.append is LoadState.Loading) {
                        item(key = "append_loading") {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator()
                            }
                        }
                    }
                }
            }
        }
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
                syncState = AlbumListSyncState.Idle
            ),
            eventHandler = object : AlbumListEventHandler {
                override fun onAlbumClick(albumId: Long) = Unit
                override fun onToggleFavorite(albumId: Long, isFavorite: Boolean) = Unit
                override fun onRefresh() = Unit
                override fun onRetry() = Unit
            }
        )
    }
}
