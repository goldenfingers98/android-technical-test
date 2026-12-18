package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.mapper

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.model.TrackResponseDto
import org.koin.core.annotation.Factory

@Factory
class TrackRemoteMapper {
    fun map(dto: TrackResponseDto): Track {
        require(dto.id > 0L) { "Track id must be positive, was ${dto.id}" }
        require(dto.albumId > 0L) { "Album id must be positive, was ${dto.albumId}" }
        require(dto.title.isNotBlank()) { "Track title must not be blank for id=${dto.id}" }
        require(dto.url.isNotBlank()) { "Track image url must not be blank for id=${dto.id}" }
        require(dto.thumbnailUrl.isNotBlank()) { "Track thumbnail url must not be blank for id=${dto.id}" }

        return Track(
            id = dto.id,
            albumId = dto.albumId,
            title = dto.title,
            imageUrl = dto.url,
            thumbnailUrl = dto.thumbnailUrl,
            isFavorite = false
        )
    }

    fun mapList(tracks: List<TrackResponseDto>): List<Track> {
        return tracks.map { map(it) }
    }
}
