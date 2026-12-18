package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import kotlinx.coroutines.flow.Flow

interface TrackDataSource {
    fun fetchAlbums(): Flow<PagingData<Track>>
}
