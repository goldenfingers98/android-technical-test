/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.TrackDetailUi
import org.koin.core.annotation.Factory

/**
 * Maps domain album items into the detail screen display model.
 */
@Factory
class TrackDetailPresenterMapper {
    /**
     * Maps an album item into the detail UI model, formatting its identifiers for display.
     * @param track Domain item to present.
     */
    fun toUi(track: Track): TrackDetailUi = TrackDetailUi(
        id = track.id.toString(),
        albumId = track.albumId.toString(),
        title = track.title,
        imageUrl = track.imageUrl,
        isFavorite = track.isFavorite
    )
}
