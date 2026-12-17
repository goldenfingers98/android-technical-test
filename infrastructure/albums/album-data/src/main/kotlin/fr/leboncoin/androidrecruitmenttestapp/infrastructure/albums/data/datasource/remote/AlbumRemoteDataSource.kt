package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.remote

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.AlbumDataSource

interface AlbumRemoteDataSource : AlbumDataSource {
    suspend fun fetchCatalog(): List<Album>
}
