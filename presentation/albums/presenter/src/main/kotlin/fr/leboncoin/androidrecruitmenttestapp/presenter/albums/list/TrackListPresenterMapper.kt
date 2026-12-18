package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list

import fr.leboncoin.androidrecruitmenttestapp.application.albums.TracksFilter
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumFilter
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListItemUi
import org.koin.core.annotation.Factory

@Factory
class TrackListPresenterMapper {
    fun toUi(track: Track): TrackListItemUi = TrackListItemUi(
        id = track.id,
        idLabel = track.id.toString(),
        albumId = track.albumId.toString(),
        title = track.title,
        thumbnailUrl = track.thumbnailUrl,
        isFavorite = track.isFavorite
    )

    fun toAlbumsFilter(filter: AlbumFilter): TracksFilter = when (filter) {
        AlbumFilter.All -> TracksFilter.All
        AlbumFilter.Favorites -> TracksFilter.Favorites
    }
}
