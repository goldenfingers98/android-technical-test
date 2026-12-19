/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.datasource

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.PagingSource
import androidx.paging.map
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.local.TrackLocalDataSource
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.dao.CatalogMetadataDao
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.dao.TrackDao
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity.CatalogMetadataEntity
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity.TrackEntity
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.mapper.TrackLocalMapper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.koin.core.annotation.Single

private const val PAGE_SIZE = 30
private const val PREFETCH_DISTANCE = 10

/**
 * Implements local catalog paging, item observation, favorites, and refresh metadata using Room.
 */
@Single
class TrackLocalDataSourceImpl(
    private val trackDao: TrackDao,
    private val catalogMetadataDao: CatalogMetadataDao,
    private val mapper: TrackLocalMapper
) : TrackLocalDataSource {

    override fun observePagedTracks(): Flow<PagingData<Track>> =
        observePagedTracks(trackDao::pagingSourceAll)

    override fun observePagedFavoriteTracks(): Flow<PagingData<Track>> =
        observePagedTracks(trackDao::pagingSourceFavorites)

    private fun observePagedTracks(
        pagingSourceFactory: () -> PagingSource<Int, TrackEntity>
    ): Flow<PagingData<Track>> =
        Pager(
            config = PagingConfig(
                pageSize = PAGE_SIZE,
                prefetchDistance = PREFETCH_DISTANCE
            ),
            pagingSourceFactory = pagingSourceFactory
        ).flow.map { pagingData ->
            pagingData.map(mapper::toDomain)
        }

    override fun observeAlbum(id: Long): Flow<Track?> {
        return trackDao.observeById(id).map { entity ->
            entity?.let(mapper::toDomain)
        }
    }

    override suspend fun setFavorite(id: Long, isFavorite: Boolean) {
        trackDao.setFavorite(id, isFavorite)
    }

    override suspend fun replaceCatalogPreservingFavorites(items: List<Track>) {
        trackDao.replaceCatalogPreservingFavorites(mapper.toEntities(items))
    }

    override suspend fun lastSuccessfulRefreshEpochMs(): Long? {
        return catalogMetadataDao.getMetadata()?.lastSuccessfulRefreshEpochMs
    }

    override suspend fun markRefreshSuccess(epochMs: Long) {
        catalogMetadataDao.upsert(
            CatalogMetadataEntity(
                id = CatalogMetadataEntity.SINGLETON_ID,
                lastSuccessfulRefreshEpochMs = epochMs
            )
        )
    }
}
