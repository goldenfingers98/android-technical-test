package fr.leboncoin.androidrecruitmenttestapp.application.albums

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.analytics.AlbumAnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.AnalyticsPort
import org.koin.core.annotation.Factory

@Factory
class TrackAlbumAnalyticsEventUseCase(
    private val analyticsPort: AnalyticsPort
) {
    operator fun invoke(event: AlbumAnalyticsEvent) {
        analyticsPort.track(event)
    }
}
