package fr.leboncoin.androidrecruitmenttestapp.tracking

import android.util.Log
import fr.leboncoin.androidrecruitmenttestapp.BuildConfig
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.spi.TrackingPort
import org.koin.core.annotation.Configuration
import org.koin.core.annotation.Module
import org.koin.core.annotation.Single

@Module
@Configuration
class TrackingModule {
    @Single(binds = [TrackingPort::class])
    fun provideTrackingPort(): TrackingPort =
        if (BuildConfig.DEBUG) DebugLoggingTrackingAdapter() else NoOpTrackingAdapter()
}

class NoOpTrackingAdapter : TrackingPort {
    override fun track(event: AnalyticsEvent) = Unit
}

class DebugLoggingTrackingAdapter : TrackingPort {
    override fun track(event: AnalyticsEvent) {
        Log.d(TAG, "track: $event")
    }

    private companion object {
        const val TAG = "AlbumsTracking"
    }
}
