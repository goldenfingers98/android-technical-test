/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.mapper

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.model.TrackResponseDto
import org.koin.core.annotation.Factory

/**
 * Converts remote album-item records into domain models.
 */
@Factory
class TrackRemoteMapper {
    /**
     * Converts one remote record into a domain album item.
     * @param track Remote response record to validate and convert.
     */
    fun map(track: TrackResponseDto): Track {
        validateTack(track)

        return Track(
            id = track.id,
            albumId = track.albumId,
            title = track.title,
            imageUrl = track.url,
            thumbnailUrl = track.thumbnailUrl,
            isFavorite = false
        )
    }

    /**
     * Validates and converts every record in a remote catalog response.
     * @param tracks Records returned by the catalog endpoint.
     */
    fun mapList(tracks: List<TrackResponseDto>): List<Track> {
        return tracks.map { map(it) }
    }

    private fun validateTack(track: TrackResponseDto) {
        require(track.id > 0L) { "Track id must be positive, was ${track.id}" }
        require(track.albumId > 0L) { "Album id must be positive, was ${track.albumId}" }
        require(track.title.isNotBlank()) { "Track title must not be blank for id=${track.id}" }
        require(track.url.isNotBlank()) { "Track image url must not be blank for id=${track.id}" }
        require(track.thumbnailUrl.isNotBlank()) { "Track thumbnail url must not be blank for id=${track.id}" }
    }
}
