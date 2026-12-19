/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.domain.albums.core

import androidx.paging.PagingData
import app.cash.turbine.test
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.TrackRepositoryPort
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.service.TrackServiceImpl
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertSame

class TrackServiceImplTest {

    @Test
    fun `observeTracks forwards all tracks request and returns repository flow`() = runTest {
        val repository = FakeTrackRepository()
        val service = TrackServiceImpl(repository)

        assertSame(repository.tracksFlow, service.observeTracks())
        assertEquals(1, repository.observeTracksCalls)
    }

    @Test
    fun `observeFavoriteTracks forwards favorite request and returns repository flow`() = runTest {
        val repository = FakeTrackRepository()
        val service = TrackServiceImpl(repository)

        assertSame(repository.favoriteTracksFlow, service.observeFavoriteTracks())
        assertEquals(1, repository.observeFavoriteTracksCalls)
    }

    @Test
    fun `observeTrack forwards positive id and returns repository flow`() = runTest {
        val repository = FakeTrackRepository()
        val service = TrackServiceImpl(repository)

        assertSame(repository.trackFlow, service.observeTrack(trackId = 42L))
        assertEquals(42L, repository.observedTrackId)
        assertEquals(1, repository.observeTrackCalls)
    }

    @Test
    fun `observeTrack rejects non-positive ids without calling repository`() = runTest {
        val repository = FakeTrackRepository()
        val service = TrackServiceImpl(repository)

        for (trackId in listOf(0L, -1L)) {
            service.observeTrack(trackId).test {
                val state = awaitItem()
                assertIs<ResourceState.Error>(state)
                assertIs<IllegalArgumentException>(state.error)
                awaitComplete()
            }
        }

        assertEquals(0, repository.observeTrackCalls)
    }

    @Test
    fun `refreshCatalog returns repository result`() = runTest {
        val repository = FakeTrackRepository().apply {
            refreshResult = Result.failure(IllegalStateException("offline"))
        }
        val service = TrackServiceImpl(repository)

        val result = service.refreshCatalog()

        assertSame(repository.refreshResult.exceptionOrNull(), result.exceptionOrNull())
        assertEquals(1, repository.refreshCatalogCalls)
    }

    @Test
    fun `setFavorite forwards id and state and returns repository result`() = runTest {
        val repository = FakeTrackRepository().apply {
            setFavoriteResult = Result.failure(IllegalStateException("write failed"))
        }
        val service = TrackServiceImpl(repository)

        val result = service.setFavorite(trackId = 42L, isFavorite = true)

        assertEquals(42L to true, repository.setFavoriteRequest)
        assertSame(repository.setFavoriteResult.exceptionOrNull(), result.exceptionOrNull())
        assertEquals(1, repository.setFavoriteCalls)
    }

    @Test
    fun `setFavorite rejects non-positive ids without calling repository`() = runTest {
        val repository = FakeTrackRepository()
        val service = TrackServiceImpl(repository)

        for (trackId in listOf(0L, -1L)) {
            val result = service.setFavorite(trackId, isFavorite = true)

            assertIs<IllegalArgumentException>(result.exceptionOrNull())
        }

        assertEquals(0, repository.setFavoriteCalls)
    }

    private class FakeTrackRepository : TrackRepositoryPort {
        val tracksFlow: Flow<PagingData<Track>> = flowOf(PagingData.empty())
        val favoriteTracksFlow: Flow<PagingData<Track>> = flowOf(PagingData.empty())
        val trackFlow: Flow<ResourceState<Track>> = flowOf(ResourceState.NotFound)
        var observedTrackId: Long? = null
        var setFavoriteRequest: Pair<Long, Boolean>? = null
        var observeTracksCalls = 0
        var observeFavoriteTracksCalls = 0
        var observeTrackCalls = 0
        var refreshCatalogCalls = 0
        var setFavoriteCalls = 0
        var refreshResult: Result<Unit> = Result.success(Unit)
        var setFavoriteResult: Result<Unit> = Result.success(Unit)

        override fun observeTracks(): Flow<PagingData<Track>> {
            observeTracksCalls++
            return tracksFlow
        }

        override fun observeFavoriteTracks(): Flow<PagingData<Track>> {
            observeFavoriteTracksCalls++
            return favoriteTracksFlow
        }

        override fun observeTrack(trackId: Long): Flow<ResourceState<Track>> {
            observeTrackCalls++
            observedTrackId = trackId
            return trackFlow
        }

        override suspend fun refreshCatalog(): Result<Unit> {
            refreshCatalogCalls++
            return refreshResult
        }

        override suspend fun setFavorite(trackId: Long, isFavorite: Boolean): Result<Unit> {
            setFavoriteCalls++
            setFavoriteRequest = trackId to isFavorite
            return setFavoriteResult
        }
    }
}
