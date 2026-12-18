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
            AnalyticsEvent.FavoriteToggled(albumId = 42L, isFavorite = true)
        )

        events.forEach(service::track)

        assertEquals(events, trackingPort.events)
    }

    private class CapturingTrackingPort : TrackingPort {
        val events = mutableListOf<AnalyticsEvent>()

        override fun track(event: AnalyticsEvent) {
            events += event
        }
    }
}
