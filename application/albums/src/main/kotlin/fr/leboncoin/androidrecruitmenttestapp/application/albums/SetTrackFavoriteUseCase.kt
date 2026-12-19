/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.application.albums

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.api.TrackServicePort
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.api.TrackingServicePort
import org.koin.core.annotation.Factory

/**
 * Changes a track's favorite state and records the change after persistence succeeds.
 */
@Factory
class SetTrackFavoriteUseCase(
    private val service: TrackServicePort,
    private val trackingService: TrackingServicePort
) {
    /**
     * Sets favorite state and emits an analytics event only after a successful update.
     * @param trackId Album ID of the track to update.
     * @param isFavorite Whether the track should be favorite.
     */
    suspend operator fun invoke(trackId: Long, isFavorite: Boolean): Result<Unit> {
        return service.setFavorite(trackId, isFavorite).onSuccess {
            trackingService.track(AnalyticsEvent.FavoriteToggled(trackId, isFavorite))
        }
    }
}
