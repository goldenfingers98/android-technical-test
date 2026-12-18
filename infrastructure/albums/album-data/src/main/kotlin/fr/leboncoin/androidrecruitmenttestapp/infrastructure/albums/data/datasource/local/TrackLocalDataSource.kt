/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.local

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.TrackDataSource
import kotlinx.coroutines.flow.Flow

/**
 * Defines local catalog, detail, favorite, and refresh-metadata operations.
 */
interface TrackLocalDataSource : TrackDataSource {
    /**
     * Observes locally stored album items as pages, optionally filtered to favorites.
     * @param favoritesOnly When true, includes only favorite items.
     */
    fun observePagedAlbums(favoritesOnly: Boolean = false): Flow<PagingData<Track>>

    /**
     * Observes one locally stored album item by Album ID.
     * @param id Album ID of the item to observe.
     */
    fun observeAlbum(id: Long): Flow<Track?>

    /**
     * Persists favorite state for one locally stored album item.
     * @param id Album ID of the item to update.
     * @param isFavorite Whether the item should be favorite.
     */
    suspend fun setFavorite(id: Long, isFavorite: Boolean)

    /**
     * Replaces catalog rows while retaining favorites for items still present in the new catalog.
     * @param items Items from the successful authoritative catalog response.
     */
    suspend fun replaceCatalogPreservingFavorites(items: List<Track>)

    /**
     * Returns the timestamp of the most recent successful catalog refresh, if one is stored.
     */
    suspend fun lastSuccessfulRefreshEpochMs(): Long?

    /**
     * Persists the time of a successful catalog refresh.
     * @param epochMs Refresh time in milliseconds since the Unix epoch.
     */
    suspend fun markRefreshSuccess(epochMs: Long)
}
