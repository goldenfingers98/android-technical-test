package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import androidx.paging.map
import fr.leboncoin.androidrecruitmenttestapp.application.albums.ObserveAlbumsUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.RefreshAlbumsUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.SetAlbumFavoriteUseCase
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail.AlbumDetailDestination
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumFilter
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListEffect
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListError
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListEventHandler
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListSyncState
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListUiState
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.navigation.Navigator
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.koin.core.annotation.KoinViewModel

private const val KEY_SELECTED_FILTER = "selected_filter"
private const val STOP_TIMEOUT_MS = 5_000L

@KoinViewModel
class AlbumListViewModel(
    private val savedStateHandle: SavedStateHandle,
    observeAlbumsUseCase: ObserveAlbumsUseCase,
    private val refreshAlbumsUseCase: RefreshAlbumsUseCase,
    private val setAlbumFavoriteUseCase: SetAlbumFavoriteUseCase,
    private val mapper: AlbumListPresenterMapper,
    private val navigator: Navigator
) : ViewModel(), AlbumListEventHandler {

    private val initialFilter = savedStateHandle.get<String>(KEY_SELECTED_FILTER)
        ?.let { runCatching { AlbumFilter.valueOf(it) }.getOrNull() }
        ?: AlbumFilter.All

    private val selectedFilter = MutableStateFlow(initialFilter)
    private val syncState = MutableStateFlow<AlbumListSyncState>(AlbumListSyncState.Loading)

    private val _effects = Channel<AlbumListEffect>(Channel.BUFFERED)
    val effects: Flow<AlbumListEffect> = _effects.receiveAsFlow()

    private var refreshJob: Job? = null

    @OptIn(ExperimentalCoroutinesApi::class)
    private val pagingFlow = selectedFilter
        .flatMapLatest { filter -> observeAlbumsUseCase(mapper.toAlbumsFilter(filter)) }
        .map { pagingData -> pagingData.map(mapper::toUi) }
        .cachedIn(viewModelScope)

    val uiState: StateFlow<AlbumListUiState> = combine(
        selectedFilter,
        syncState
    ) { filter, sync ->
        AlbumListUiState(
            albums = pagingFlow,
            selectedFilter = filter,
            syncState = sync
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
        initialValue = AlbumListUiState(
            albums = pagingFlow,
            selectedFilter = initialFilter,
            syncState = AlbumListSyncState.Loading
        )
    )

    init {
        launchRefresh()
    }

    override fun onRefresh() {
        syncState.value = AlbumListSyncState.Refreshing
        launchRefresh()
    }

    override fun onRetry() {
        syncState.value = AlbumListSyncState.Loading
        launchRefresh()
    }

    override fun onAlbumClick(albumId: Long) {
        navigator.navigateTo(AlbumDetailDestination(albumId))
    }

    override fun onFilterSelected(filter: AlbumFilter) {
        savedStateHandle[KEY_SELECTED_FILTER] = filter.name
        selectedFilter.value = filter
    }

    override fun onToggleFavorite(albumId: Long, isFavorite: Boolean) {
        viewModelScope.launch {
            if (setAlbumFavoriteUseCase(albumId, isFavorite).isFailure) {
                _effects.send(AlbumListEffect.FavoriteUpdateFailed)
            }
        }
    }

    private fun launchRefresh() {
        refreshJob?.cancel()
        refreshJob = viewModelScope.launch {
            if (refreshAlbumsUseCase().isSuccess) {
                syncState.value = AlbumListSyncState.Idle
            } else {
                syncState.value = AlbumListSyncState.Stale(AlbumListError.CatalogRefreshFailed)
            }
        }
    }
}
