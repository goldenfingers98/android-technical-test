/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list

import androidx.compose.runtime.Immutable
import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

/**
 * Represents catalog synchronization status independently of paging content.
 */
@Immutable
sealed interface TrackListSyncState {
    /**
     * Indicates that no catalog synchronization is currently running or failing.
     */
    data object Idle : TrackListSyncState

    /**
     * Indicates that the initial catalog synchronization is in progress.
     */
    data object Loading : TrackListSyncState

    /**
     * Indicates that a user-requested catalog refresh is in progress.
     */
    data object Refreshing : TrackListSyncState

    /**
     * Indicates refresh failure while previously cached items remain available.
     * @param error Reason the latest refresh failed.
     */
    data class Stale(val error: TrackListError) : TrackListSyncState

    /**
     * Indicates a catalog or favorite-action failure that is not represented as stale cached data.
     * @param error Reason synchronization failed.
     */
    data class Error(val error: TrackListError) : TrackListSyncState
}

/**
 * Selects all tracks or only tracks marked as favorites.
 */
enum class TrackListFilter {
    All,
    Favorites
}

/**
 * Identifies catalog-refresh and favorite-update failures shown by the list.
 */
enum class TrackListError {
    CatalogRefreshFailed,
    FavoriteUpdateFailed
}

/**
 * Holds the selected filter, paged list content, and synchronization status.
 */
@Immutable
data class TrackListUiState(
    val tracks: Flow<PagingData<TrackListItemUi>> = emptyFlow(),
    val selectedFilter: TrackListFilter = TrackListFilter.All,
    val syncState: TrackListSyncState = TrackListSyncState.Idle
)
