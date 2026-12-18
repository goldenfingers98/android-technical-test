package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list

import androidx.compose.runtime.Stable

@Stable
interface TrackListEventHandler {
    fun onTrackClick(trackId: Long)
    fun onToggleFavorite(trackId: Long, isFavorite: Boolean)
    fun onFilterSelected(filter: AlbumFilter)
    fun onRefresh()
    fun onRetry()
}
