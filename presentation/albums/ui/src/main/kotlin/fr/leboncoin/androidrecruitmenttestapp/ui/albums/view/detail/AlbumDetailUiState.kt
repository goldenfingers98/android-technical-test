package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail

import androidx.compose.runtime.Immutable

enum class AlbumDetailError {
    LoadFailed,
    FavoriteUpdateFailed
}

@Immutable
sealed interface AlbumDetailUiState {
    data object Loading : AlbumDetailUiState
    data class Content(
        val album: AlbumDetailUi,
        val actionError: AlbumDetailError? = null
    ) : AlbumDetailUiState
    data object NotFound : AlbumDetailUiState
    data class Error(val error: AlbumDetailError) : AlbumDetailUiState
}
