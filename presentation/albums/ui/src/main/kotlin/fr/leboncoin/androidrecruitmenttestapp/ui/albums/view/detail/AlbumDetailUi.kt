package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail

import androidx.compose.runtime.Immutable

@Immutable
data class AlbumDetailUi(
    val id: Long,
    val albumGroupingId: Long,
    val title: String,
    val imageUrl: String,
    val isFavorite: Boolean
)
