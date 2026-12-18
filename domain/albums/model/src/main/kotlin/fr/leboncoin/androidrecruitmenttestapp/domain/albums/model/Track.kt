/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.domain.albums.model

/**
 * Represents one catalog album item, including its Album ID, Album Grouping ID, artwork, and favorite state.
 */
data class Track(
    val id: Long,
    val albumId: Long,
    val title: String,
    val imageUrl: String,
    val thumbnailUrl: String,
    val isFavorite: Boolean = false
)
