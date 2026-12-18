/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list

/**
 * Represents one-time list effects that are handled outside persistent UI state.
 */
sealed interface TrackListEffect {
    /**
     * Signals that an item favorite update failed and user feedback should be shown.
     */
    data object FavoriteUpdateFailed : TrackListEffect
}
