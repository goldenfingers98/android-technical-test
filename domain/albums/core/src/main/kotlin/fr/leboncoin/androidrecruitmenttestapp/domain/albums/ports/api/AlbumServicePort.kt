package fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.api

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import kotlinx.coroutines.flow.Flow

interface AlbumServicePort {
    fun observeAlbums(favoritesOnly: Boolean = false): Flow<PagingData<Album>>

    fun observeAlbum(albumId: Long): Flow<ResourceState<Album>>

    suspend fun refreshCatalog(): Result<Unit>

    suspend fun setFavorite(albumId: Long, isFavorite: Boolean): Result<Unit>
}
