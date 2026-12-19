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
 * Observes the paged album-item catalog and records that the catalog was viewed.
 */
@Factory
class ObserveTracksUseCase(
    private val service: TrackServicePort,
    private val trackingService: TrackingServicePort
) {
    /**
     * Returns catalog pages for the selected filter and emits a catalog-viewed analytics event.
     * @param filter Selects all album items or favorites only.
     */
    operator fun invoke(filter: TracksFilter = TracksFilter.All): Flow<PagingData<Track>> {
        trackingService.track(AnalyticsEvent.CatalogViewed)
        return when (filter) {
            TracksFilter.All -> service.observeTracks()
            TracksFilter.Favorites -> service.observeFavoriteTracks()
        }
    }
}
