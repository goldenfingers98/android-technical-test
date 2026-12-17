package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import kotlinx.coroutines.flow.Flow

interface AlbumDataSource {
    fun fetchAlbums(): Flow<PagingData<Album>>
}
