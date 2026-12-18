/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import kotlinx.coroutines.flow.Flow

/**
 * Defines a paged source of album items for data-layer consumers.
 */
interface TrackDataSource {
    /**
     * Returns album items as a paging flow.
     */
    fun fetchAlbums(): Flow<PagingData<Track>>
}
