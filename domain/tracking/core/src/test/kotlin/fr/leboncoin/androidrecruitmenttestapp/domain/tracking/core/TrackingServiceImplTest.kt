/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.domain.tracking.core

import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.spi.TrackingPort
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.service.TrackingServiceImpl
import kotlin.test.Test
import kotlin.test.assertEquals

class TrackingServiceImplTest {

    @Test
    fun `track forwards domain events unchanged`() {
        val trackingPort = CapturingTrackingPort()
        val service = TrackingServiceImpl(trackingPort)
        val events = listOf(
            AnalyticsEvent.CatalogViewed,
            AnalyticsEvent.TrackSelected(trackId = 42L),
            AnalyticsEvent.FavoriteToggled(trackId = 42L, isFavorite = true)
        )

        events.forEach(service::track)

        assertEquals(events, trackingPort.events)
    }

    @Test
    fun `track ignores non-fatal tracking port failures`() {
        val service = TrackingServiceImpl(ThrowingTrackingPort())

        service.track(AnalyticsEvent.CatalogViewed)
    }

    private class ThrowingTrackingPort : TrackingPort {
        override fun track(event: AnalyticsEvent) {
            throw IllegalStateException("Analytics unavailable")
        }
    }

    private class CapturingTrackingPort : TrackingPort {
        val events = mutableListOf<AnalyticsEvent>()

        override fun track(event: AnalyticsEvent) {
            events += event
        }
    }
}
