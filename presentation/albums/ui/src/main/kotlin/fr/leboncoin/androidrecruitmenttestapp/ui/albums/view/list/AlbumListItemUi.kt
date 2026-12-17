package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list

import androidx.compose.runtime.Immutable

@Immutable
data class AlbumListItemUi(
    val id: Long,
    val albumGroupingId: Long,
    val title: String,
    val thumbnailUrl: String,
    val isFavorite: Boolean
)
