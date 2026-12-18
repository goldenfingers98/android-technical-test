package fr.leboncoin.androidrecruitmenttestapp.domain.albums.model

data class Track(
    val id: Long,
    val albumId: Long,
    val title: String,
    val imageUrl: String,
    val thumbnailUrl: String,
    val isFavorite: Boolean = false
)
