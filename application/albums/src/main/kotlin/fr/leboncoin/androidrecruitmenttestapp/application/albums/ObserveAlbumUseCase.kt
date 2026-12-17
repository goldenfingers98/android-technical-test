package fr.leboncoin.androidrecruitmenttestapp.application.albums

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.AlbumRepositoryPort
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import org.koin.core.annotation.Factory

@Factory
class ObserveAlbumUseCase(
    private val repository: AlbumRepositoryPort
) {
    operator fun invoke(albumId: Long): Flow<ResourceState<Album>> {
        if (albumId <= 0L) {
            return flowOf(ResourceState.Error(IllegalArgumentException("Album id must be positive, was $albumId")))
        }
        return repository.observeAlbum(albumId)
    }
}
