package fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list

sealed interface AlbumListEffect {
    data object FavoriteUpdateFailed : AlbumListEffect
}
