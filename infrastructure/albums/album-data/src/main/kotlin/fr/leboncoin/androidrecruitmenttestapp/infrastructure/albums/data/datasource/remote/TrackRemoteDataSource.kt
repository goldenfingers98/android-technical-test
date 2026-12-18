/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.remote

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.TrackDataSource

/**
 * Defines remote catalog operations supplied by the network adapter.
 */
interface TrackRemoteDataSource : TrackDataSource {
    /**
     * Fetches and maps the complete remote catalog of album items.
     */
    suspend fun fetchCatalog(): List<Track>
}
