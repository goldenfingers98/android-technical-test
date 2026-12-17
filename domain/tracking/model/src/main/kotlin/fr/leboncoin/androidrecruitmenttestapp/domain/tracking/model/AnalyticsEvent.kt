package fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model

sealed interface AnalyticsEvent {
    data object CatalogViewed : AnalyticsEvent
    data object CatalogRefreshed : AnalyticsEvent
    data class AlbumSelected(val albumId: Long) : AnalyticsEvent
    data class FavoriteToggled(val albumId: Long, val isFavorite: Boolean) : AnalyticsEvent
}
