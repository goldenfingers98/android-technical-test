package fr.leboncoin.androidrecruitmenttestapp.application.albums

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.AlbumRepositoryPort
import org.koin.core.annotation.Factory

@Factory
class RefreshAlbumsUseCase(
    private val repository: AlbumRepositoryPort
) {
    suspend operator fun invoke(): Result<Unit> = repository.refreshCatalog()
}
