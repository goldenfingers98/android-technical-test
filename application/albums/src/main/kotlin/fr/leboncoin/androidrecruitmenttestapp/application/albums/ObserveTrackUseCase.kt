/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.application.albums

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.api.TrackServicePort
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.api.TrackingServicePort
import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Factory

/**
 * Observes one album item by Album ID and records valid item selections.
 */
@Factory
class ObserveTrackUseCase(
    private val service: TrackServicePort,
    private val trackingService: TrackingServicePort
) {
    /**
     * Observes the item state and records a selection when the Album ID is positive.
     * @param trackId Album ID of the item to observe.
     */
    operator fun invoke(trackId: Long): Flow<ResourceState<Track>> {
        if (trackId > 0L) {
            trackingService.track(AnalyticsEvent.TrackSelected(trackId))
        }
        return service.observeTrack(trackId)
    }
}
