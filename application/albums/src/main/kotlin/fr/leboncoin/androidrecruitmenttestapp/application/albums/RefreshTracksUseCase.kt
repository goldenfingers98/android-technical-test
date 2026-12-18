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
 * Refreshes the catalog and records successful refreshes for analytics.
 */
@Factory
class RefreshTracksUseCase(
    private val service: TrackServicePort,
    private val trackingService: TrackingServicePort
) {
    /**
     * Refreshes the catalog, emitting a refresh event only when the operation succeeds.
     */
    suspend operator fun invoke(): Result<Unit> {
        return service.refreshCatalog().onSuccess {
            trackingService.track(AnalyticsEvent.CatalogRefreshed)
        }
    }
}
