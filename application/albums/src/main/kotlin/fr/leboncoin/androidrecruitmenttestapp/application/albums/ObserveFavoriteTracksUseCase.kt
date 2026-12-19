/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.application.albums

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.api.TrackServicePort
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.api.TrackingServicePort
import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Factory

/**
 * Observes locally favorited tracks and records that the favorites catalog was viewed.
 */
@Factory
class ObserveFavoriteTracksUseCase(
    private val service: TrackServicePort,
    private val trackingService: TrackingServicePort
) {
    /**
     * Returns pages for favorite tracks and emits a favorites-catalog-viewed analytics event.
     */
    operator fun invoke(): Flow<PagingData<Track>> {
        trackingService.track(AnalyticsEvent.FavoriteCatalogViewed)
        return service.observeFavoriteTracks()
    }
}
