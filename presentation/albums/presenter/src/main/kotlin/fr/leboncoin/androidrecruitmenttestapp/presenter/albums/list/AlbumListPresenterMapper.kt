package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list

import fr.leboncoin.androidrecruitmenttestapp.application.albums.AlbumsFilter
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumFilter
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListItemUi
import org.koin.core.annotation.Factory

@Factory
class AlbumListPresenterMapper {
    fun toUi(album: Album): AlbumListItemUi = AlbumListItemUi(
        id = album.id,
        albumGroupingId = album.albumGroupingId,
        title = album.title,
        thumbnailUrl = album.thumbnailUrl,
        isFavorite = album.isFavorite
    )

    fun toAlbumsFilter(filter: AlbumFilter): AlbumsFilter = when (filter) {
        AlbumFilter.All -> AlbumsFilter.All
        AlbumFilter.Favorites -> AlbumsFilter.Favorites
    }
}
