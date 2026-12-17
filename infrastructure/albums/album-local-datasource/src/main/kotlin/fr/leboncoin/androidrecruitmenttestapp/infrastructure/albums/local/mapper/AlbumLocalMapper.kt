package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.mapper

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity.AlbumEntity
import org.koin.core.annotation.Factory

@Factory
class AlbumLocalMapper {
    fun toDomain(entity: AlbumEntity): Album = Album(
        id = entity.id,
        albumGroupingId = entity.albumGroupingId,
        title = entity.title,
        imageUrl = entity.imageUrl,
        thumbnailUrl = entity.thumbnailUrl,
        isFavorite = entity.isFavorite
    )

    fun toEntity(album: Album): AlbumEntity = AlbumEntity(
        id = album.id,
        albumGroupingId = album.albumGroupingId,
        title = album.title,
        imageUrl = album.imageUrl,
        thumbnailUrl = album.thumbnailUrl,
        isFavorite = album.isFavorite
    )

    fun toEntities(albums: List<Album>): List<AlbumEntity> = albums.map(::toEntity)
}
