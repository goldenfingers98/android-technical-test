package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail

import androidx.compose.runtime.Immutable

@Immutable
data class TrackDetailUi(
    val id: String,
    val albumId: String,
    val title: String,
    val imageUrl: String,
    val isFavorite: Boolean
)
