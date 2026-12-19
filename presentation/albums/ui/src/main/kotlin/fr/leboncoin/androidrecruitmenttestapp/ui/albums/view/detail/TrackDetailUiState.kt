/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail

import androidx.compose.runtime.Immutable

/**
 * Identifies an item-load failure or a failed favorite update.
 */
enum class TrackDetailError {
    LoadFailed,
    FavoriteUpdateFailed
}

/**
 * Models the detail view’s loading, content, missing-item, and failure states.
 */
@Immutable
sealed interface TrackDetailUiState {
    /**
     * Indicates that the detail item is being loaded.
     */
    data object Loading : TrackDetailUiState

    /**
     * Carries the loaded item and any recoverable favorite-action error.
     * @param track Display-ready item details.
     * @param actionError Error from the most recent detail action, if any.
     */
    data class Content(
        val track: TrackDetailUi,
        val actionError: TrackDetailError? = null
    ) : TrackDetailUiState

    /**
     * Indicates that no local track exists for the requested Album ID.
     */
    data object NotFound : TrackDetailUiState

    /**
     * Carries an error that prevents the detail item from being shown.
     * @param error Reason the detail content could not be loaded.
     */
    data class Error(val error: TrackDetailError) : TrackDetailUiState
}
