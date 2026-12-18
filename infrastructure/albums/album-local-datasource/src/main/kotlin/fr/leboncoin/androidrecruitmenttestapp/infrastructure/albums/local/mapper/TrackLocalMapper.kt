package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.mapper

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity.TrackEntity
import org.koin.core.annotation.Factory

@Factory
class TrackLocalMapper {
    fun toDomain(entity: TrackEntity): Track = Track(
        id = entity.id,
        albumId = entity.albumGroupingId,
        title = entity.title,
        imageUrl = entity.imageUrl,
        thumbnailUrl = entity.thumbnailUrl,
        isFavorite = entity.isFavorite
    )

    fun toEntity(track: Track): TrackEntity = TrackEntity(
        id = track.id,
        albumGroupingId = track.albumId,
        title = track.title,
        imageUrl = track.imageUrl,
        thumbnailUrl = track.thumbnailUrl,
        isFavorite = track.isFavorite
    )

    fun toEntities(tracks: List<Track>): List<TrackEntity> = tracks.map(::toEntity)
}
