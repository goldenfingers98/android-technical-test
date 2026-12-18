package fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import kotlinx.coroutines.flow.Flow

interface TrackRepositoryPort {
    fun observeTracks(favoritesOnly: Boolean = false): Flow<PagingData<Track>>

    fun observeTrack(trackId: Long): Flow<ResourceState<Track>>

    suspend fun refreshCatalog(): Result<Unit>

    suspend fun setFavorite(trackId: Long, isFavorite: Boolean): Result<Unit>
}
