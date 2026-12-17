package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.mapper

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.model.AlbumResponseDto
import org.koin.core.annotation.Factory

@Factory
class AlbumRemoteMapper {
    fun map(dto: AlbumResponseDto): Album {
        require(dto.id > 0L) { "Album id must be positive, was ${dto.id}" }
        require(dto.albumId > 0L) { "Album grouping id must be positive, was ${dto.albumId}" }
        require(dto.title.isNotBlank()) { "Album title must not be blank for id=${dto.id}" }
        require(dto.url.isNotBlank()) { "Album image url must not be blank for id=${dto.id}" }
        require(dto.thumbnailUrl.isNotBlank()) { "Album thumbnail url must not be blank for id=${dto.id}" }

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
