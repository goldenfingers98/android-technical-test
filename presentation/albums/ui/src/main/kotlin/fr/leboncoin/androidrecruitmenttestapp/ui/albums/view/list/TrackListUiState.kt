package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list

import androidx.compose.runtime.Immutable
import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

@Immutable
sealed interface TrackListSyncState {
    data object Idle : TrackListSyncState
    data object Loading : TrackListSyncState
    data object Refreshing : TrackListSyncState
    data class Stale(val error: TrackListError) : TrackListSyncState
    data class Error(val error: TrackListError) : TrackListSyncState
}

enum class AlbumFilter {
    All,
    Favorites
}

enum class TrackListError {
    CatalogRefreshFailed,
    FavoriteUpdateFailed
}

@Immutable
data class TrackListUiState(
    val tracks: Flow<PagingData<TrackListItemUi>> = emptyFlow(),
    val selectedFilter: AlbumFilter = AlbumFilter.All,
    val syncState: TrackListSyncState = TrackListSyncState.Idle
)
