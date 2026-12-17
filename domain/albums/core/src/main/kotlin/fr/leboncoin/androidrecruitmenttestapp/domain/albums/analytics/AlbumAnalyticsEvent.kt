package fr.leboncoin.androidrecruitmenttestapp.domain.albums.analytics

sealed interface AlbumAnalyticsEvent {
    data object CatalogViewed : AlbumAnalyticsEvent
    data object CatalogRefreshed : AlbumAnalyticsEvent
    data class AlbumSelected(val albumId: Long) : AlbumAnalyticsEvent
    data class FavoriteToggled(val albumId: Long, val isFavorite: Boolean) : AlbumAnalyticsEvent
}
