/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.mapper

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity.TrackEntity
import org.koin.core.annotation.Factory

/**
 * Converts album items between domain models and Room entities.
 */
@Factory
class TrackLocalMapper {
    /**
     * Converts a Room row into the domain album-item model.
     * @param entity Persisted row to convert.
     */
    fun toDomain(entity: TrackEntity): Track = Track(
        id = entity.id,
        albumId = entity.albumId,
        title = entity.title,
        imageUrl = entity.imageUrl,
        thumbnailUrl = entity.thumbnailUrl,
        isFavorite = entity.isFavorite
    )

    /**
     * Converts a domain album item into a Room row.
     * @param track Domain item to convert.
     */
    fun toEntity(track: Track): TrackEntity = TrackEntity(
        id = track.id,
        albumId = track.albumId,
        title = track.title,
        imageUrl = track.imageUrl,
        thumbnailUrl = track.thumbnailUrl,
        isFavorite = track.isFavorite
    )

    /**
     * Converts a collection of domain items into Room rows.
     * @param tracks Items to convert.
     */
    fun toEntities(tracks: List<Track>): List<TrackEntity> = tracks.map(::toEntity)
}
