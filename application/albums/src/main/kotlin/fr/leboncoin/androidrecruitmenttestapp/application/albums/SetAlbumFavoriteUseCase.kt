package fr.leboncoin.androidrecruitmenttestapp.application.albums

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.AlbumRepositoryPort
import org.koin.core.annotation.Factory

@Factory
class SetAlbumFavoriteUseCase(
    private val repository: AlbumRepositoryPort
) {
    suspend operator fun invoke(albumId: Long, isFavorite: Boolean): Result<Unit> {
        if (albumId <= 0L) {
            return Result.failure(IllegalArgumentException("Album id must be positive, was $albumId"))
        }
        return repository.setFavorite(albumId, isFavorite)
    }
}
