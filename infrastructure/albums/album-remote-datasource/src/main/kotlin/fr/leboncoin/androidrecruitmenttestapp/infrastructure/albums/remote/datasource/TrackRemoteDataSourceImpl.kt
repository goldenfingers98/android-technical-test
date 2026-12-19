/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.datasource

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.remote.TrackRemoteDataSource
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.mapper.TrackRemoteMapper
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.model.TrackResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import org.koin.core.annotation.Single

/**
 * Fetches the catalog JSON over Ktor and maps it into domain tracks.
 */
@Single
class TrackRemoteDataSourceImpl(
    private val httpClient: HttpClient,
    private val mapper: TrackRemoteMapper
) : TrackRemoteDataSource {

    override suspend fun fetchCatalog(): List<Track> {
        val tracks: List<TrackResponseDto> = httpClient
            .get(TRACKS_PATH)
            .body()
        return mapper.mapList(tracks)
    }

    companion object {
        private const val TRACKS_PATH = "android-technical-test/technical-test.json"
    }
}
