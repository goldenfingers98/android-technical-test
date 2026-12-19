/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list

import androidx.compose.runtime.Stable

/**
 * Defines user actions available from the catalog list content.
 */
@Stable
interface TrackListEventHandler {
    /**
     * Requests navigation to the selected track.
     * @param trackId Track ID of the selected item.
     */
    fun onTrackClick(trackId: Long)

    /**
     * Requests a favorite-state change for an item.
     * @param trackId Track ID of the item to update.
     * @param isFavorite The desired favorite state.
     */
    fun onToggleFavorite(trackId: Long, isFavorite: Boolean)

    /**
     * Requests a change to the catalog filter.
     * @param filter Filter selected by the user.
     */
    fun onFilterSelected(filter: TrackListFilter)

    /**
     * Requests a catalog refresh.
     */
    fun onRefresh()

    /**
     * Retries a failed catalog synchronization.
     */
    fun onRetry()
}
