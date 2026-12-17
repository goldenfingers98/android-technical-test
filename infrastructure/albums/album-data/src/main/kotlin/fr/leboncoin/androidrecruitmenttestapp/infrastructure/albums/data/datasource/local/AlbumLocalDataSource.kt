package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.local

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.AlbumDataSource
import kotlinx.coroutines.flow.Flow

interface AlbumLocalDataSource : AlbumDataSource {
    fun observePagedAlbums(favoritesOnly: Boolean = false): Flow<PagingData<Album>>

    fun observeAlbum(id: Long): Flow<Album?>

    suspend fun setFavorite(id: Long, isFavorite: Boolean)

    suspend fun replaceCatalogPreservingFavorites(items: List<Album>)

    suspend fun lastSuccessfulRefreshEpochMs(): Long?

    suspend fun markRefreshSuccess(epochMs: Long)
}
