package fr.leboncoin.androidrecruitmenttestapp.application.albums

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.AlbumRepositoryPort
import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Factory

@Factory
class ObserveAlbumsUseCase(
    private val repository: AlbumRepositoryPort
) {
    operator fun invoke(): Flow<PagingData<Album>> = repository.observeAlbums()
}
