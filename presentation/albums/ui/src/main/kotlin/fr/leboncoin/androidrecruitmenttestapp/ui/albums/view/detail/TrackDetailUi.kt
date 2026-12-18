/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail

import androidx.compose.runtime.Immutable

/**
 * Contains the display-ready identifiers, title, artwork, and favorite state for item detail.
 */
@Immutable
data class TrackDetailUi(
    val id: String,
    val albumId: String,
    val title: String,
    val imageUrl: String,
    val isFavorite: Boolean
)
