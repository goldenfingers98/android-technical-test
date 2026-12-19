/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.repository

import androidx.paging.PagingData
import androidx.paging.testing.asSnapshot
import app.cash.turbine.test
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.local.TrackLocalDataSource
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.remote.TrackRemoteDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.io.IOException
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class TrackRepositoryAdapterTest {

    @Test
    fun `refreshCatalog populates local cache and records refresh timestamp`() = runTest {
        val local = FakeTrackLocalDataSource()
        val remote = FakeTrackRemoteDataSource {
            listOf(track(1L, 1L, "First"), track(2L, 1L, "Second"))
        }
        val repository = TrackRepositoryAdapter(local, remote)

        val result = repository.refreshCatalog()

        assertTrue(result.isSuccess)
        assertNotNull(local.lastSuccessfulRefreshEpochMs())
        val snapshot = repository.observeTracks().asSnapshot()
        assertEquals(listOf(1L, 2L), snapshot.map { it.id })
    }

    @Test
    fun `refreshCatalog with empty successful response clears local cache`() = runTest {
        val local = FakeTrackLocalDataSource(
            initial = listOf(
                track(1L, 1L, "Favorite", isFavorite = true),
                track(2L, 1L, "Not Favorite")
            )
        )
        val remote = FakeTrackRemoteDataSource { emptyList() }
        val repository = TrackRepositoryAdapter(local, remote)

        val result = repository.refreshCatalog()

        assertTrue(result.isSuccess)
        val snapshot = repository.observeTracks().asSnapshot()
        assertTrue(snapshot.isEmpty())
    }

    @Test
    fun `observeTracks returns the complete local catalog`() = runTest {
        val repository = TrackRepositoryAdapter(
            FakeTrackLocalDataSource(
                initial = listOf(
                    track(1L, 1L, "Favorite", isFavorite = true),
                    track(2L, 1L, "Not Favorite")
                )
            ),
            FakeTrackRemoteDataSource { emptyList() }
        )

        val snapshot = repository.observeTracks().asSnapshot()

        assertEquals(listOf(1L, 2L), snapshot.map { it.id })
    }

    @Test
    fun `observeFavoriteTracks returns only locally favorite tracks`() = runTest {
        val repository = TrackRepositoryAdapter(
            FakeTrackLocalDataSource(
                initial = listOf(
                    track(1L, 1L, "Favorite", isFavorite = true),
                    track(2L, 1L, "Not Favorite")
                )
            ),
            FakeTrackRemoteDataSource { emptyList() }
        )

        val snapshot = repository.observeFavoriteTracks().asSnapshot()

        assertEquals(listOf(1L), snapshot.map { it.id })
    }

    @Test
    fun `refreshCatalog failure with stale cache preserves cached rows`() = runTest {
        val local = FakeTrackLocalDataSource(
            initial = listOf(track(1L, 1L, "Cached", isFavorite = true))
        )
        val remote = FakeTrackRemoteDataSource { throw IOException("Network down") }
        val repository = TrackRepositoryAdapter(local, remote)

        val result = repository.refreshCatalog()

        assertTrue(result.isFailure)
        val snapshot = repository.observeTracks().asSnapshot()
        assertEquals(listOf(1L), snapshot.map { it.id })
        assertTrue(snapshot.single().isFavorite)
    }

    @Test
    fun `refreshCatalog failure with empty cache returns failure`() = runTest {
        val local = FakeTrackLocalDataSource()
        val remote = FakeTrackRemoteDataSource { throw IOException("Offline") }
        val repository = TrackRepositoryAdapter(local, remote)

        val result = repository.refreshCatalog()

        assertTrue(result.isFailure)
        val snapshot = repository.observeTracks().asSnapshot()
        assertTrue(snapshot.isEmpty())
    }

    @Test
    fun `refreshCatalog preserves retained favorites and deletes absent rows even if favorite`() =
        runTest {
        val local = FakeTrackLocalDataSource(
            initial = listOf(
                track(1L, 1L, "Keep Fav", isFavorite = true),
                track(2L, 1L, "Absent Fav", isFavorite = true)
            )
        )
        val remote = FakeTrackRemoteDataSource {
            listOf(track(1L, 1L, "Keep Fav Updated"), track(3L, 2L, "New"))
        }
        val repository = TrackRepositoryAdapter(local, remote)

        val result = repository.refreshCatalog()

        assertTrue(result.isSuccess)
        val snapshot = repository.observeTracks().asSnapshot()
        assertEquals(listOf(1L, 3L), snapshot.map { it.id })
        assertTrue(snapshot.first { it.id == 1L }.isFavorite)
        assertFalse(snapshot.first { it.id == 3L }.isFavorite)
    }

    @Test
    fun `refreshCatalog mapping failure does not corrupt existing cache`() = runTest {
        val local = FakeTrackLocalDataSource(
            initial = listOf(track(1L, 1L, "Valid Cached"))
        )
        val remote = FakeTrackRemoteDataSource {
            throw IllegalArgumentException("Malformed DTO")
        }
        val repository = TrackRepositoryAdapter(local, remote)

        val result = repository.refreshCatalog()

        assertTrue(result.isFailure)
        val snapshot = repository.observeTracks().asSnapshot()
        assertEquals(listOf(1L), snapshot.map { it.id })
    }

    @Test
    fun `observeTrack emits Loading then Success`() = runTest {
        val local = FakeTrackLocalDataSource(initial = listOf(track(5L, 1L, "Five")))
        val remote = FakeTrackRemoteDataSource { emptyList() }
        val repository = TrackRepositoryAdapter(local, remote)

        repository.observeTrack(5L).test {
            assertEquals(ResourceState.Loading, awaitItem())
            val state = awaitItem()
            assertTrue(state is ResourceState.Success && state.data.title == "Five")
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `observeTrack emits NotFound when local row is missing`() = runTest {
        val repository = TrackRepositoryAdapter(
            FakeTrackLocalDataSource(),
            FakeTrackRemoteDataSource { emptyList() }
        )

        repository.observeTrack(99L).test {
            assertEquals(ResourceState.Loading, awaitItem())
            assertEquals(ResourceState.NotFound, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `observeTrack emits Error when local data source flow fails`() = runTest {
        val failure = IOException("Database unavailable")
        val repository = TrackRepositoryAdapter(
            FakeTrackLocalDataSource(observeTrackFailure = failure),
            FakeTrackRemoteDataSource { emptyList() }
        )

        repository.observeTrack(5L).test {
            assertEquals(ResourceState.Loading, awaitItem())
            val state = awaitItem()
            assertTrue(state is ResourceState.Error && state.error === failure)
            cancelAndIgnoreRemainingEvents()
        }
    }

    private fun track(id: Long, groupingId: Long, title: String, isFavorite: Boolean = false) = Track(
        id = id,
        albumId = groupingId,
        title = title,
        imageUrl = "https://example.com/$id.png",
        thumbnailUrl = "https://example.com/thumb/$id.png",
        isFavorite = isFavorite
    )

    private class FakeTrackRemoteDataSource(
        private val onFetch: suspend () -> List<Track>
    ) : TrackRemoteDataSource {
        override suspend fun fetchCatalog(): List<Track> = onFetch()

        override fun observePagedTracks(): Flow<PagingData<Track>> = flow {
            emit(PagingData.from(fetchCatalog()))
        }
    }

    private class FakeTrackLocalDataSource(
        initial: List<Track> = emptyList(),
        private val observeTrackFailure: Throwable? = null
    ) : TrackLocalDataSource {
        private val tracksFlow = MutableStateFlow(initial)
        private var lastRefreshMs: Long? = null

        override fun observePagedTracks(): Flow<PagingData<Track>> =
            tracksFlow.take(1).map { PagingData.from(it) }

        override fun observePagedFavoriteTracks(): Flow<PagingData<Track>> =
            tracksFlow.take(1).map { list ->
                PagingData.from(list.filter { it.isFavorite })
            }

        override fun observeTrack(id: Long): Flow<Track?> {
            observeTrackFailure?.let { failure ->
                return flow { throw failure }
            }
            return tracksFlow.map { list -> list.find { it.id == id } }
        }

        override suspend fun setFavorite(id: Long, isFavorite: Boolean) {
            tracksFlow.value = tracksFlow.value.map {
                if (it.id == id) it.copy(isFavorite = isFavorite) else it
            }
        }

        override suspend fun replaceCatalogPreservingFavorites(items: List<Track>) {
            val favoriteIds = tracksFlow.value.filter { it.isFavorite }.map { it.id }.toSet()
            tracksFlow.value = items.map { it.copy(isFavorite = it.id in favoriteIds) }
        }

        override suspend fun lastSuccessfulRefreshEpochMs(): Long? = lastRefreshMs

        override suspend fun markRefreshSuccess(epochMs: Long) {
            lastRefreshMs = epochMs
        }
    }
}
