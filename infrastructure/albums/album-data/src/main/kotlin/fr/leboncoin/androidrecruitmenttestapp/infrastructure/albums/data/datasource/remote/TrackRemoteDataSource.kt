package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.remote

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.TrackDataSource

interface TrackRemoteDataSource : TrackDataSource {
    suspend fun fetchCatalog(): List<Track>
}
