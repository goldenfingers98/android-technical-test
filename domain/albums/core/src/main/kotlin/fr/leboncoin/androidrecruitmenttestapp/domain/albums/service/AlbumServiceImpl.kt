package fr.leboncoin.androidrecruitmenttestapp.domain.albums.service

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.api.AlbumServicePort
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.AlbumRepositoryPort
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import org.koin.core.annotation.Single

@Single(binds = [AlbumServicePort::class])
class AlbumServiceImpl(
    private val repository: AlbumRepositoryPort
) : AlbumServicePort {

    override fun observeAlbums(favoritesOnly: Boolean): Flow<PagingData<Album>> =
        repository.observeAlbums(favoritesOnly)

    override fun observeAlbum(albumId: Long): Flow<ResourceState<Album>> {
        if (albumId <= 0L) {
            return flowOf(ResourceState.Error(IllegalArgumentException("Album id must be positive, was $albumId")))
        }
        return repository.observeAlbum(albumId)
    }

    override suspend fun refreshCatalog(): Result<Unit> = repository.refreshCatalog()

    override suspend fun setFavorite(albumId: Long, isFavorite: Boolean): Result<Unit> {
        if (albumId <= 0L) {
            return Result.failure(IllegalArgumentException("Album id must be positive, was $albumId"))
        }
        return repository.setFavorite(albumId, isFavorite)
    }
}
