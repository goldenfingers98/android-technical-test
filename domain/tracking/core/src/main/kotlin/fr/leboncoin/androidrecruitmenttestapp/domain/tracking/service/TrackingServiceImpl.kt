package fr.leboncoin.androidrecruitmenttestapp.domain.tracking.service

import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.api.TrackingServicePort
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.spi.TrackingPort
import org.koin.core.annotation.Single

@Single(binds = [TrackingServicePort::class])
class TrackingServiceImpl(
    private val trackingPort: TrackingPort
) : TrackingServicePort {
    override fun track(event: AnalyticsEvent) {
        trackingPort.track(event)
    }
}
