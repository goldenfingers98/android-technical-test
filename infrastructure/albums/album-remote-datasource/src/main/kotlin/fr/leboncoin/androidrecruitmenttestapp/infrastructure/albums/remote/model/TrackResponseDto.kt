/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.model

import kotlinx.serialization.Serializable

/**
 * Represents one album-item record decoded from the remote catalog JSON.
 */
@Serializable
data class TrackResponseDto(
    val id: Long,
    val albumId: Long,
    val title: String,
    val url: String,
    val thumbnailUrl: String
)
