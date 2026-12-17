package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail

import androidx.compose.runtime.Stable

@Stable
interface AlbumDetailEventHandler {
    fun onToggleFavorite(isFavorite: Boolean)
}
