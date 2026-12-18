package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.datasource

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.local.AlbumLocalDataSource
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.dao.AlbumDao
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.dao.CatalogMetadataDao
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity.CatalogMetadataEntity
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.mapper.AlbumLocalMapper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.koin.core.annotation.Single

private const val PAGE_SIZE = 30
private const val PREFETCH_DISTANCE = 10

@Single
class AlbumLocalDataSourceImpl(
    private val albumDao: AlbumDao,
    private val catalogMetadataDao: CatalogMetadataDao,
    private val mapper: AlbumLocalMapper
) : AlbumLocalDataSource {

    override fun fetchAlbums(): Flow<PagingData<Album>> = observePagedAlbums(favoritesOnly = false)

    override fun observePagedAlbums(favoritesOnly: Boolean): Flow<PagingData<Album>> {
        return Pager(
            config = PagingConfig(
                pageSize = PAGE_SIZE,
                prefetchDistance = PREFETCH_DISTANCE,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                if (favoritesOnly) {
                    albumDao.pagingSourceFavorites()
                } else {
                    albumDao.pagingSourceAll()
                }
            }
        ).flow.map { pagingData ->
            pagingData.map(mapper::toDomain)
        }
    }

    override fun observeAlbum(id: Long): Flow<Album?> {
        return albumDao.observeById(id).map { entity ->
            entity?.let(mapper::toDomain)
        }
    }

    override suspend fun setFavorite(id: Long, isFavorite: Boolean) {
        albumDao.setFavorite(id, isFavorite)
    }

    override suspend fun replaceCatalogPreservingFavorites(items: List<Album>) {
        albumDao.replaceCatalogPreservingFavorites(mapper.toEntities(items))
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
