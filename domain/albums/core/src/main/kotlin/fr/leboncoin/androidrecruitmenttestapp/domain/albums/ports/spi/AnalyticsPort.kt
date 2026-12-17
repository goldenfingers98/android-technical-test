package fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.analytics.AlbumAnalyticsEvent

interface AnalyticsPort {
    fun track(event: AlbumAnalyticsEvent)
}
