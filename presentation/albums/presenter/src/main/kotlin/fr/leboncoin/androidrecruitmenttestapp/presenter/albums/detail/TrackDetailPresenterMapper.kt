package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.TrackDetailUi
import org.koin.core.annotation.Factory

@Factory
class TrackDetailPresenterMapper {
    fun toUi(track: Track): TrackDetailUi = TrackDetailUi(
        id = track.id.toString(),
        albumId = track.albumId.toString(),
        title = track.title,
        imageUrl = track.imageUrl,
        isFavorite = track.isFavorite
    )
}
