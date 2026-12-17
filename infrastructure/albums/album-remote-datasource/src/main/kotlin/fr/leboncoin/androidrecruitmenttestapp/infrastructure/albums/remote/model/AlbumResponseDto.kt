package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class AlbumResponseDto(
    val id: Long,
    val albumId: Long,
    val title: String,
    val url: String,
    val thumbnailUrl: String
)
