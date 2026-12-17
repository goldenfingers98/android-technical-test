package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.mapper

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.model.AlbumResponseDto
import org.koin.core.annotation.Factory

@Factory
class AlbumRemoteMapper {
    fun map(dto: AlbumResponseDto): Album {
        return Album(
            id = dto.id,
            albumGroupingId = dto.albumId,
            title = dto.title,
            imageUrl = dto.url,
            thumbnailUrl = dto.thumbnailUrl,
            isFavorite = false
        )
    }

    fun mapList(dtos: List<AlbumResponseDto>): List<Album> {
        return dtos.map { map(it) }
    }
}
