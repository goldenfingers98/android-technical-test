/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.domain.albums.service

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.api.TrackServicePort
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.TrackRepositoryPort
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import org.koin.core.annotation.Single

/**
 * Validates album-item identifiers and delegates domain operations to the repository port.
 */
@Single(binds = [TrackServicePort::class])
class TrackServiceImpl(
    private val repository: TrackRepositoryPort
) : TrackServicePort {

    override fun observeTracks(): Flow<PagingData<Track>> =
        repository.observeTracks()

    override fun observeFavoriteTracks(): Flow<PagingData<Track>> =
        repository.observeFavoriteTracks()

    override fun observeTrack(trackId: Long): Flow<ResourceState<Track>> {
        if (trackId <= 0L) {
            return flowOf(ResourceState.Error(IllegalArgumentException("Track id must be positive, was $trackId")))
        }
        return repository.observeTrack(trackId)
    }

    override suspend fun refreshCatalog(): Result<Unit> = repository.refreshCatalog()

    override suspend fun setFavorite(trackId: Long, isFavorite: Boolean): Result<Unit> {
        if (trackId <= 0L) {
            return Result.failure(IllegalArgumentException("Track id must be positive, was $trackId"))
        }
        return repository.setFavorite(trackId, isFavorite)
    }
}
