/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list

import androidx.compose.runtime.Immutable

/**
 * Contains the display-ready fields and favorite state for one catalog row.
 */
@Immutable
data class TrackListItemUi(
    val id: Long,
    val idLabel: String,
    val albumId: String,
    val title: String,
    val thumbnailUrl: String,
    val isFavorite: Boolean
)
