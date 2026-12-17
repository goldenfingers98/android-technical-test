package fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.spi

import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent

interface TrackingPort {
    fun track(event: AnalyticsEvent)
}
