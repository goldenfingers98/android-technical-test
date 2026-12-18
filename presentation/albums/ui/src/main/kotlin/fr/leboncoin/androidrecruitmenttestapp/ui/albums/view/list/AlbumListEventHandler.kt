package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list

import androidx.compose.runtime.Stable

@Stable
interface AlbumListEventHandler {
    fun onAlbumClick(albumId: Long)
    fun onToggleFavorite(albumId: Long, isFavorite: Boolean)
    fun onFilterSelected(filter: AlbumFilter)
    fun onRefresh()
    fun onRetry()
}
