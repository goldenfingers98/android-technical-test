package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.repository

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.AlbumRepositoryPort
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.local.AlbumLocalDataSource
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.remote.AlbumRemoteDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import org.koin.core.annotation.Single

@Single(binds = [AlbumRepositoryPort::class])
class AlbumRepositoryAdapter(
    private val localDataSource: AlbumLocalDataSource,
    private val remoteDataSource: AlbumRemoteDataSource
) : AlbumRepositoryPort {

    override fun observeAlbums(favoritesOnly: Boolean): Flow<PagingData<Album>> =
        localDataSource.observePagedAlbums(favoritesOnly)

    override fun observeAlbum(albumId: Long): Flow<ResourceState<Album>> {
        return localDataSource.observeAlbum(albumId)
            .map { album ->
                if (album != null) {
                    ResourceState.Success(album)
                } else {
                    ResourceState.Error(NoSuchElementException("Album $albumId not found"))
                }
            }
            .onStart { emit(ResourceState.Loading) }
    }

    override suspend fun refreshCatalog(): Result<Unit> = runCatching {
        val items = remoteDataSource.fetchCatalog()
        localDataSource.replaceCatalogPreservingFavorites(items)
        localDataSource.markRefreshSuccess(System.currentTimeMillis())
    }

    override suspend fun setFavorite(albumId: Long, isFavorite: Boolean): Result<Unit> = runCatching {
        localDataSource.setFavorite(albumId, isFavorite)
    }
}
