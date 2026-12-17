package fr.leboncoin.androidrecruitmenttestapp.domain.albums.model

data class Album(
    val id: Long,
    val albumGroupingId: Long,
    val title: String,
    val imageUrl: String,
    val thumbnailUrl: String,
    val isFavorite: Boolean = false,
)