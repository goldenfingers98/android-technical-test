/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail

import androidx.compose.runtime.Stable

/**
 * Defines user actions available from the album-item detail content.
 */
@Stable
interface TrackDetailEventHandler {
    /**
     * Requests a change to the detail item’s favorite state.
     * @param isFavorite The desired favorite state.
     */
    fun onToggleFavorite(isFavorite: Boolean)
}
