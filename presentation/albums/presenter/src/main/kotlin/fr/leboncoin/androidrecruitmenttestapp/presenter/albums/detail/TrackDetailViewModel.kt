/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.leboncoin.androidrecruitmenttestapp.application.albums.ObserveTrackUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.SetTrackFavoriteUseCase
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.TrackDetailError
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.TrackDetailEventHandler
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.TrackDetailUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.annotation.InjectedParam
import org.koin.core.annotation.KoinViewModel

/**
 * Observes one album item and handles favorite changes for the detail screen.
 */
@KoinViewModel
class TrackDetailViewModel(
    @InjectedParam private val trackId: Long,
    observeAlbumUseCase: ObserveTrackUseCase,
    private val setAlbumFavoriteUseCase: SetTrackFavoriteUseCase,
    private val mapper: TrackDetailPresenterMapper
) : ViewModel(), TrackDetailEventHandler {

    private val _uiState = MutableStateFlow<TrackDetailUiState>(TrackDetailUiState.Loading)
    val uiState: StateFlow<TrackDetailUiState> = _uiState.asStateFlow()

    init {
        observeAlbumUseCase(trackId)
            .onEach { state ->
                _uiState.value = when (state) {
                    ResourceState.Loading -> TrackDetailUiState.Loading
                    is ResourceState.Success -> TrackDetailUiState.Content(mapper.toUi(state.data))
                    ResourceState.NotFound -> TrackDetailUiState.NotFound
                    is ResourceState.Error -> TrackDetailUiState.Error(TrackDetailError.LoadFailed)
                }
            }
            .launchIn(viewModelScope)
    }

    override fun onToggleFavorite(isFavorite: Boolean) {
        viewModelScope.launch {
            if (setAlbumFavoriteUseCase(trackId, isFavorite).isFailure) {
                _uiState.update { current ->
                    if (current is TrackDetailUiState.Content) {
                        current.copy(actionError = TrackDetailError.FavoriteUpdateFailed)
                    } else {
                        current
                    }
                }
            }
        }
    }
}
