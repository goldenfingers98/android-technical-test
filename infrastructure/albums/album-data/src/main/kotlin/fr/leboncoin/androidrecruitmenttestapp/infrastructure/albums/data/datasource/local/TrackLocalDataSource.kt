package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.local

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.TrackDataSource
import kotlinx.coroutines.flow.Flow

interface TrackLocalDataSource : TrackDataSource {
    fun observePagedAlbums(favoritesOnly: Boolean = false): Flow<PagingData<Track>>

    fun observeAlbum(id: Long): Flow<Track?>

    suspend fun setFavorite(id: Long, isFavorite: Boolean)

    suspend fun replaceCatalogPreservingFavorites(items: List<Track>)

    suspend fun lastSuccessfulRefreshEpochMs(): Long?

    suspend fun markRefreshSuccess(epochMs: Long)
}
