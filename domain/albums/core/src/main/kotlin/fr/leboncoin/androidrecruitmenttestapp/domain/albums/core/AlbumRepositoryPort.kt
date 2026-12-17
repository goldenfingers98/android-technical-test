package fr.leboncoin.androidrecruitmenttestapp.domain.albums.core

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import kotlinx.coroutines.flow.Flow

interface AlbumRepositoryPort {
    fun observeAlbums(): Flow<PagingData<Album>>

    fun observeAlbum(albumId: Long): Flow<ResourceState<Album>>

    suspend fun refreshCatalog(): CatalogRefreshResult

    suspend fun setFavorite(albumId: Long, isFavorite: Boolean): Result<Unit>
}