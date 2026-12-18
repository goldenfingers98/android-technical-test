package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail

import androidx.compose.runtime.Immutable

enum class TrackDetailError {
    LoadFailed,
    FavoriteUpdateFailed
}

@Immutable
sealed interface TrackDetailUiState {
    data object Loading : TrackDetailUiState
    data class Content(
        val track: TrackDetailUi,
        val actionError: TrackDetailError? = null
    ) : TrackDetailUiState
    data object NotFound : TrackDetailUiState
    data class Error(val error: TrackDetailError) : TrackDetailUiState
}
