package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail

import androidx.compose.runtime.Stable

@Stable
interface TrackDetailEventHandler {
    fun onToggleFavorite(isFavorite: Boolean)
}
