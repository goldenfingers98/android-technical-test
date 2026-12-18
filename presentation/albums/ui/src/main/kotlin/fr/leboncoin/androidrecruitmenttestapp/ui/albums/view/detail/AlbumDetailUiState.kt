package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail

import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.R

enum class AlbumDetailError(
    @StringRes val messageResource: Int
) {
    LoadFailed(R.string.albums_detail_error_load),
    FavoriteUpdateFailed(R.string.albums_error_favorite)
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
