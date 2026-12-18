package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list

import androidx.compose.runtime.Immutable

@Immutable
data class TrackListItemUi(
    val id: Long,
    val idLabel: String,
    val albumId: String,
    val title: String,
    val thumbnailUrl: String,
    val isFavorite: Boolean
)
