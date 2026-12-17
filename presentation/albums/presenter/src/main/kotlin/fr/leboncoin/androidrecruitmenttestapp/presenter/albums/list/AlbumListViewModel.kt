package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import androidx.paging.map
import fr.leboncoin.androidrecruitmenttestapp.application.albums.ObserveAlbumsUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.RefreshAlbumsUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.SetAlbumFavoriteUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.TrackAlbumAnalyticsEventUseCase
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.analytics.AlbumAnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListError
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListEventHandler
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListSyncState
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.annotation.KoinViewModel

@KoinViewModel
class AlbumListViewModel(
    observeAlbumsUseCase: ObserveAlbumsUseCase,
    private val refreshAlbumsUseCase: RefreshAlbumsUseCase,
    private val setAlbumFavoriteUseCase: SetAlbumFavoriteUseCase,
    private val trackAnalyticsEventUseCase: TrackAlbumAnalyticsEventUseCase,
    private val mapper: AlbumListPresenterMapper
) : ViewModel(), AlbumListEventHandler {

    private val pagingFlow = observeAlbumsUseCase()
        .map { pagingData -> pagingData.map(mapper::toUi) }
        .cachedIn(viewModelScope)

    private val _uiState = MutableStateFlow(
        AlbumListUiState(
            albums = pagingFlow,
            syncState = AlbumListSyncState.Loading
        )
    )
    val uiState: StateFlow<AlbumListUiState> = _uiState.asStateFlow()

    init {
        trackAnalyticsEventUseCase(AlbumAnalyticsEvent.CatalogViewed)
        refresh(AlbumListSyncState.Loading)
    }

    override fun onRefresh() {
        refresh(AlbumListSyncState.Refreshing)
    }

    override fun onRetry() {
        refresh(AlbumListSyncState.Loading)
    }

    override fun onAlbumClick(albumId: Long) {
        trackAnalyticsEventUseCase(AlbumAnalyticsEvent.AlbumSelected(albumId))
    }

    override fun onToggleFavorite(albumId: Long, isFavorite: Boolean) {
        viewModelScope.launch {
            val result = setAlbumFavoriteUseCase(albumId, isFavorite)
            if (result.isSuccess) {
                trackAnalyticsEventUseCase(AlbumAnalyticsEvent.FavoriteToggled(albumId, isFavorite))
            } else {
                _uiState.update { it.copy(syncState = AlbumListSyncState.Error(AlbumListError.FavoriteUpdateFailed)) }
            }
        }
    }

    private fun refresh(pendingState: AlbumListSyncState) {
        viewModelScope.launch {
            _uiState.update { it.copy(syncState = pendingState) }
            if (refreshAlbumsUseCase().isSuccess) {
                onRefreshSuccess()
            } else {
                onRefreshFailure()
            }
        }
    }

    private fun onRefreshSuccess() {
        trackAnalyticsEventUseCase(AlbumAnalyticsEvent.CatalogRefreshed)
        _uiState.update { it.copy(syncState = AlbumListSyncState.Idle) }
    }

    private fun onRefreshFailure() {
        _uiState.update {
            it.copy(syncState = AlbumListSyncState.Stale(AlbumListError.CatalogRefreshFailed))
        }
    }
}
