package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import androidx.paging.map
import fr.leboncoin.androidrecruitmenttestapp.application.albums.AlbumsFilter
import fr.leboncoin.androidrecruitmenttestapp.application.albums.ObserveAlbumsUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.SetAlbumFavoriteUseCase
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail.AlbumDetailDestination
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list.AlbumListPresenterMapper
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumFilter
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListError
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListEventHandler
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListSyncState
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListUiState
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.navigation.Navigator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.annotation.KoinViewModel

@KoinViewModel
class FavoriteAlbumsViewModel(
    observeAlbumsUseCase: ObserveAlbumsUseCase,
    private val setAlbumFavoriteUseCase: SetAlbumFavoriteUseCase,
    private val mapper: AlbumListPresenterMapper,
    private val navigator: Navigator
) : ViewModel(), AlbumListEventHandler {

    private val pagingFlow = observeAlbumsUseCase(AlbumsFilter.Favorites)
        .map { pagingData -> pagingData.map(mapper::toUi) }
        .cachedIn(viewModelScope)

    private val _uiState = MutableStateFlow(
        AlbumListUiState(
            albums = pagingFlow,
            selectedFilter = AlbumFilter.Favorites,
            syncState = AlbumListSyncState.Idle
        )
    )
    val uiState: StateFlow<AlbumListUiState> = _uiState.asStateFlow()

    override fun onAlbumClick(albumId: Long) {
        navigator.navigateTo(AlbumDetailDestination(albumId))
    }

    override fun onFilterSelected(filter: AlbumFilter) {
        if (filter == AlbumFilter.All) {
            navigator.goBack()
        }
    }

    override fun onToggleFavorite(albumId: Long, isFavorite: Boolean) {
        viewModelScope.launch {
            if (setAlbumFavoriteUseCase(albumId, isFavorite).isFailure) {
                _uiState.update { it.copy(syncState = AlbumListSyncState.Error(AlbumListError.FavoriteUpdateFailed)) }
            }
        }
    }

    override fun onRefresh() = Unit

    override fun onRetry() = Unit
}
