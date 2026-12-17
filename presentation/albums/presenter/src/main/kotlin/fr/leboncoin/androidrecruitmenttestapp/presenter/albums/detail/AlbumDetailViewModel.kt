package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.leboncoin.androidrecruitmenttestapp.application.albums.ObserveAlbumUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.SetAlbumFavoriteUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.TrackAlbumAnalyticsEventUseCase
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.analytics.AlbumAnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.AlbumDetailError
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.AlbumDetailEventHandler
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.AlbumDetailUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.annotation.InjectedParam
import org.koin.core.annotation.KoinViewModel

@KoinViewModel
class AlbumDetailViewModel(
    @InjectedParam private val albumId: Long,
    observeAlbumUseCase: ObserveAlbumUseCase,
    private val setAlbumFavoriteUseCase: SetAlbumFavoriteUseCase,
    private val trackAnalyticsEventUseCase: TrackAlbumAnalyticsEventUseCase,
    private val mapper: AlbumDetailPresenterMapper
) : ViewModel(), AlbumDetailEventHandler {

    private val _uiState = MutableStateFlow<AlbumDetailUiState>(AlbumDetailUiState.Loading)
    val uiState: StateFlow<AlbumDetailUiState> = _uiState.asStateFlow()

    init {
        observeAlbumUseCase(albumId)
            .onEach { state ->
                _uiState.value = when (state) {
                    ResourceState.Loading -> AlbumDetailUiState.Loading
                    is ResourceState.Success -> AlbumDetailUiState.Content(mapper.toUi(state.data))
                    ResourceState.NotFound -> AlbumDetailUiState.NotFound
                    is ResourceState.Error -> AlbumDetailUiState.Error(AlbumDetailError.LoadFailed)
                }
            }
            .launchIn(viewModelScope)
    }

    override fun onToggleFavorite(isFavorite: Boolean) {
        viewModelScope.launch {
            val result = setAlbumFavoriteUseCase(albumId, isFavorite)
            if (result.isSuccess) {
                // TODO, we need to apply decorator pattern instead of usecase
                trackAnalyticsEventUseCase(AlbumAnalyticsEvent.FavoriteToggled(albumId, isFavorite))
            } else {
                _uiState.update { current ->
                    if (current is AlbumDetailUiState.Content) {
                        current.copy(actionError = AlbumDetailError.FavoriteUpdateFailed)
                    } else {
                        current
                    }
                }
            }
        }
    }
}
