/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.repository

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.TrackRepositoryPort
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.local.TrackLocalDataSource
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.remote.TrackRemoteDataSource
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import org.koin.core.annotation.Single

/**
 * Implements offline-first catalog access by observing local data and reconciling successful remote refreshes.
 */
@Single(binds = [TrackRepositoryPort::class])
class TrackRepositoryAdapter(
    private val localDataSource: TrackLocalDataSource,
    private val remoteDataSource: TrackRemoteDataSource
) : TrackRepositoryPort {

    override fun observeTracks(): Flow<PagingData<Track>> =
        localDataSource.observePagedTracks()

    override fun observeFavoriteTracks(): Flow<PagingData<Track>> =
        localDataSource.observePagedFavoriteTracks()

    override fun observeTrack(trackId: Long): Flow<ResourceState<Track>> {
        return localDataSource.observeTrack(trackId)
            .map { track ->
                if (track != null) {
                    ResourceState.Success(track)
                } else {
                    ResourceState.NotFound
                }
            }
            .onStart { emit(ResourceState.Loading) }
            .catch { emit(ResourceState.Error(it)) }
    }

    override suspend fun refreshCatalog(): Result<Unit> = runCatching {
        val items = remoteDataSource.fetchCatalog()
        localDataSource.replaceCatalogPreservingFavorites(items)
        localDataSource.markRefreshSuccess(System.currentTimeMillis())
    }.onFailure { if (it is CancellationException) throw it }

    override suspend fun setFavorite(trackId: Long, isFavorite: Boolean): Result<Unit> = runCatching {
        localDataSource.setFavorite(trackId, isFavorite)
    }.onFailure { if (it is CancellationException) throw it }
}
