/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model

/**
 * Describes the analytics events emitted by album catalog use cases.
 */
sealed interface AnalyticsEvent {
    /**
     * Records that the catalog was opened for observation.
     */
    data object CatalogViewed : AnalyticsEvent

    /**
     * Records that the favorites catalog was opened for observation.
     */
    data object FavoriteCatalogViewed : AnalyticsEvent

    /**
     * Records a successful catalog refresh.
     */
    data object CatalogRefreshed : AnalyticsEvent

    /**
     * Records selection of an album item.
     * @param trackId Album ID of the selected item.
     */
    data class TrackSelected(val trackId: Long) : AnalyticsEvent

    /**
     * Records an album item's favorite-state change.
     * @param albumId Album ID of the updated item.
     * @param isFavorite Whether the item is now favorite.
     */
    data class FavoriteToggled(val albumId: Long, val isFavorite: Boolean) : AnalyticsEvent
}
