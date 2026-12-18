/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import androidx.paging.map
import fr.leboncoin.androidrecruitmenttestapp.application.albums.ObserveTracksUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.SetTrackFavoriteUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.TracksFilter
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail.TrackDetailDestination
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list.TrackListPresenterMapper
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumFilter
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListError
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListEventHandler
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListSyncState
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListUiState
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.navigation.Navigator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.annotation.KoinViewModel

/**
 * Supplies the favorites paging stream and handles favorite-list navigation and actions.
 */
@KoinViewModel
class FavoriteTracksViewModel(
    observeAlbumsUseCase: ObserveTracksUseCase,
    private val setAlbumFavoriteUseCase: SetTrackFavoriteUseCase,
    private val mapper: TrackListPresenterMapper,
    private val navigator: Navigator
) : ViewModel(), TrackListEventHandler {

    private val pagingFlow = observeAlbumsUseCase(TracksFilter.Favorites)
        .map { pagingData -> pagingData.map(mapper::toUi) }
        .cachedIn(viewModelScope)

    private val _uiState = MutableStateFlow(
        TrackListUiState(
            tracks = pagingFlow,
            selectedFilter = AlbumFilter.Favorites,
            syncState = TrackListSyncState.Idle
        )
    )
    val uiState: StateFlow<TrackListUiState> = _uiState.asStateFlow()

    override fun onTrackClick(trackId: Long) {
        navigator.navigateTo(TrackDetailDestination(trackId))
    }

    override fun onFilterSelected(filter: AlbumFilter) {
        if (filter == AlbumFilter.All) {
            navigator.goBack()
        }
    }

    override fun onToggleFavorite(trackId: Long, isFavorite: Boolean) {
        viewModelScope.launch {
            if (setAlbumFavoriteUseCase(trackId, isFavorite).isFailure) {
                _uiState.update { it.copy(syncState = TrackListSyncState.Error(TrackListError.FavoriteUpdateFailed)) }
            }
        }
    }

    override fun onRefresh() = Unit

    override fun onRetry() = Unit
}
