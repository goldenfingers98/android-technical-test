/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.tracking

import android.util.Log
import fr.leboncoin.androidrecruitmenttestapp.BuildConfig
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.spi.TrackingPort
import org.koin.core.annotation.Configuration
import org.koin.core.annotation.Module
import org.koin.core.annotation.Single

/**
 * Selects the debug logging or release no-op analytics adapter for the app.
 */
@Module
@Configuration
class TrackingModule {
    /**
     * Provides debug logging in debug builds and disables analytics logging in release builds.
     */
    @Single(binds = [TrackingPort::class])
    fun provideTrackingPort(): TrackingPort =
        if (BuildConfig.DEBUG) DebugLoggingTrackingAdapter() else NoOpTrackingAdapter()
}

/**
 * Discards analytics events when event logging is disabled.
 */
class NoOpTrackingAdapter : TrackingPort {
    override fun track(event: AnalyticsEvent) = Unit
}

/**
 * Writes analytics events to the Android log in debug builds.
 */
class DebugLoggingTrackingAdapter : TrackingPort {
    override fun track(event: AnalyticsEvent) {
        Log.d(TAG, "track: $event")
    }

    private companion object {
        const val TAG = "AlbumsTracking"
    }
}
