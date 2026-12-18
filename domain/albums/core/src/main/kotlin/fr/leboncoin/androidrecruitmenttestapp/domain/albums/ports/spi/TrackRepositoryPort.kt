/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import kotlinx.coroutines.flow.Flow

/**
 * Defines the domain-owned persistence and catalog access contract for album items.
 */
interface TrackRepositoryPort {
    /**
     * Observes album items as pages, optionally restricted to favorites.
     * @param favoritesOnly When `true`, includes only favorite items.
     */
    fun observeTracks(favoritesOnly: Boolean = false): Flow<PagingData<Track>>

    /**
     * Observes the locally stored state of one Album ID.
     * @param trackId Album ID of the item to observe.
     */
    fun observeTrack(trackId: Long): Flow<ResourceState<Track>>

    /**
     * Fetches the authoritative catalog and reconciles it with local storage.
     */
    suspend fun refreshCatalog(): Result<Unit>

    /**
     * Sets the favorite state for one album item.
     * @param trackId Album ID of the item to update.
     * @param isFavorite Whether the item should be favorite.
     */
    suspend fun setFavorite(trackId: Long, isFavorite: Boolean): Result<Unit>
}
