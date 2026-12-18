package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import androidx.paging.map
import fr.leboncoin.androidrecruitmenttestapp.application.albums.ObserveTracksUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.RefreshTracksUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.SetTrackFavoriteUseCase
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail.TrackDetailDestination
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumFilter
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListEffect
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListError
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListEventHandler
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListSyncState
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListUiState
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
class TrackListViewModel(
    private val savedStateHandle: SavedStateHandle,
    observeAlbumsUseCase: ObserveTracksUseCase,
    private val refreshAlbumsUseCase: RefreshTracksUseCase,
    private val setAlbumFavoriteUseCase: SetTrackFavoriteUseCase,
    private val mapper: TrackListPresenterMapper,
    private val navigator: Navigator
) : ViewModel(), TrackListEventHandler {

    private val initialFilter = savedStateHandle.get<String>(KEY_SELECTED_FILTER)
        ?.let { runCatching { AlbumFilter.valueOf(it) }.getOrNull() }
        ?: AlbumFilter.All

    private val selectedFilter = MutableStateFlow(initialFilter)
    private val syncState = MutableStateFlow<TrackListSyncState>(TrackListSyncState.Loading)

    private val _effects = Channel<TrackListEffect>(Channel.BUFFERED)
    val effects: Flow<TrackListEffect> = _effects.receiveAsFlow()

    private var refreshJob: Job? = null

    @OptIn(ExperimentalCoroutinesApi::class)
    private val pagingFlow = selectedFilter
        .flatMapLatest { filter -> observeAlbumsUseCase(mapper.toAlbumsFilter(filter)) }
        .map { pagingData -> pagingData.map(mapper::toUi) }
        .cachedIn(viewModelScope)

    val uiState: StateFlow<TrackListUiState> = combine(
        selectedFilter,
        syncState
    ) { filter, sync ->
        TrackListUiState(
            tracks = pagingFlow,
            selectedFilter = filter,
            syncState = sync
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
        initialValue = TrackListUiState(
            tracks = pagingFlow,
            selectedFilter = initialFilter,
            syncState = TrackListSyncState.Loading
        )
    )

    init {
        launchRefresh()
    }

    override fun onRefresh() {
        syncState.value = TrackListSyncState.Refreshing
        launchRefresh()
    }

    override fun onRetry() {
        syncState.value = TrackListSyncState.Loading
        launchRefresh()
    }

    override fun onTrackClick(trackId: Long) {
        navigator.navigateTo(TrackDetailDestination(trackId))
    }

    override fun onFilterSelected(filter: AlbumFilter) {
        savedStateHandle[KEY_SELECTED_FILTER] = filter.name
        selectedFilter.value = filter
    }

    override fun onToggleFavorite(trackId: Long, isFavorite: Boolean) {
        viewModelScope.launch {
            if (setAlbumFavoriteUseCase(trackId, isFavorite).isFailure) {
                _effects.send(TrackListEffect.FavoriteUpdateFailed)
            }
        }
    }

    private fun launchRefresh() {
        refreshJob?.cancel()
        refreshJob = viewModelScope.launch {
            if (refreshAlbumsUseCase().isSuccess) {
                syncState.value = TrackListSyncState.Idle
            } else {
                syncState.value = TrackListSyncState.Stale(TrackListError.CatalogRefreshFailed)
            }
        }
    }
}
