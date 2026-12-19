/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.datasource

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.remote.TrackRemoteDataSource
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.mapper.TrackRemoteMapper
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.model.TrackResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.koin.core.annotation.Single

/**
 * Fetches the catalog JSON over Ktor and maps it into domain album items.
 */
@Single
class TrackRemoteDataSourceImpl(
    private val httpClient: HttpClient,
    private val mapper: TrackRemoteMapper
) : TrackRemoteDataSource {


    override fun observePagedTracks(): Flow<PagingData<Track>> = flow {
        // Pagination is simulated for demonstration purposes since the static test API does not support paginated requests.
        emit(PagingData.from(fetchCatalog()))
    }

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
