package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.AlbumDetailUi
import org.koin.core.annotation.Factory

@Factory
class AlbumDetailPresenterMapper {
    fun toUi(album: Album): AlbumDetailUi = AlbumDetailUi(
        id = album.id,
        albumGroupingId = album.albumGroupingId,
        title = album.title,
        imageUrl = album.imageUrl,
        isFavorite = album.isFavorite
    )
}
