package fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.api

import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent

interface TrackingServicePort {
    fun track(event: AnalyticsEvent)
}
