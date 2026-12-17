package fr.leboncoin.androidrecruitmenttestapp.tracking

import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.spi.TrackingPort
import org.koin.core.annotation.Configuration
import org.koin.core.annotation.Module
import org.koin.core.annotation.Single

@Module
@Configuration
class TrackingModule {
    @Single(binds = [TrackingPort::class])
    fun provideTrackingPort(): TrackingPort = NoOpTrackingAdapter()
}

class NoOpTrackingAdapter : TrackingPort {
    override fun track(event: AnalyticsEvent) = Unit
}
