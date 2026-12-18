package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list

sealed interface TrackListEffect {
    data object FavoriteUpdateFailed : TrackListEffect
}
