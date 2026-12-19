/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.domain.tracking.service

import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.api.TrackingServicePort
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.spi.TrackingPort
import org.koin.core.annotation.Single

/**
 * Delegates analytics events to the configured tracking port.
 */
@Single(binds = [TrackingServicePort::class])
class TrackingServiceImpl(
    private val trackingPort: TrackingPort
) : TrackingServicePort {
    /**
     * Ignores analytics failures so they cannot affect user flows.
     */
    override fun track(event: AnalyticsEvent) {
        try {
            trackingPort.track(event)
        } catch (_: Exception) {
            // Analytics is best-effort and must not interrupt the business operation.
            // we need to inject a logger and log the error
        }
    }
}
