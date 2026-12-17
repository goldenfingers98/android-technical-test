package fr.leboncoin.androidrecruitmenttestapp.application.albums

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.api.AlbumServicePort
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Factory

@Factory
class ObserveAlbumUseCase(
    private val service: AlbumServicePort
) {
    operator fun invoke(albumId: Long): Flow<ResourceState<Album>> = service.observeAlbum(albumId)
}
