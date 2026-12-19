/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListItemUi
import org.koin.core.annotation.Factory

/**
 * Maps domain tracks into list-row presentation models.
 */
@Factory
class TrackListPresenterMapper {
    /**
     * Maps an album item into the immutable list-row UI model.
     * @param track Domain item to present.
     */
    fun toUi(track: Track): TrackListItemUi = TrackListItemUi(
        id = track.id,
        idLabel = track.id.toString(),
        albumId = track.albumId.toString(),
        title = track.title,
        thumbnailUrl = track.thumbnailUrl,
        isFavorite = track.isFavorite
    )
}
