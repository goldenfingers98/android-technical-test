package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list

import androidx.compose.runtime.Immutable
import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

@Immutable
sealed interface AlbumListSyncState {
    data object Idle : AlbumListSyncState
    data object Loading : AlbumListSyncState
    data object Refreshing : AlbumListSyncState
    data class Stale(val error: AlbumListError) : AlbumListSyncState
    data class Error(val error: AlbumListError) : AlbumListSyncState
}

enum class AlbumFilter {
    All,
    Favorites
}

enum class AlbumListError {
    CatalogRefreshFailed,
    FavoriteUpdateFailed
}

@Immutable
data class AlbumListUiState(
    val albums: Flow<PagingData<AlbumListItemUi>> = emptyFlow(),
    val selectedFilter: AlbumFilter = AlbumFilter.All,
    val syncState: AlbumListSyncState = AlbumListSyncState.Idle
)
