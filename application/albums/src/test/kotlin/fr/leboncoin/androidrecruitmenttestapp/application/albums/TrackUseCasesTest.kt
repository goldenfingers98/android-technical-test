/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.application.albums

import androidx.paging.PagingData
import app.cash.turbine.test
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.TrackRepositoryPort
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.service.TrackServiceImpl
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.spi.TrackingPort
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.service.TrackingServiceImpl
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.test.runTest
import java.io.IOException
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

class TrackUseCasesTest {

    @Test
    fun `ObserveTracksUseCase delegates to all tracks and tracks CatalogViewed`() = runTest {
        val repository = FakeTrackRepository()
        val trackingPort = FakeTrackingPort()
        val service = TrackServiceImpl(repository)
        val trackingService = TrackingServiceImpl(trackingPort)
        val useCase = ObserveTracksUseCase(service, trackingService)

        useCase().test {
            awaitItem()
            awaitComplete()
        }
        assertEquals(1, repository.observeTracksCalls)
        assertEquals(0, repository.observeFavoriteTracksCalls)

        assertEquals(listOf<AnalyticsEvent>(AnalyticsEvent.CatalogViewed), trackingPort.events)
    }

    @Test
    fun `ObserveFavoriteTracksUseCase delegates to favorites and tracks FavoriteCatalogViewed`() =
        runTest {
            val repository = FakeTrackRepository()
            val trackingPort = FakeTrackingPort()
            val service = TrackServiceImpl(repository)
            val trackingService = TrackingServiceImpl(trackingPort)
            val useCase = ObserveFavoriteTracksUseCase(service, trackingService)

            useCase().test {
            awaitItem()
            awaitComplete()
        }
            assertEquals(0, repository.observeTracksCalls)
        assertEquals(1, repository.observeFavoriteTracksCalls)
            assertEquals(
                listOf<AnalyticsEvent>(AnalyticsEvent.FavoriteCatalogViewed),
                trackingPort.events
            )
    }

    @Test
    fun `RefreshTracksUseCase propagates success and failure and tracks CatalogRefreshed on success`() = runTest {
        val repository = FakeTrackRepository()
        val trackingPort = FakeTrackingPort()
        val service = TrackServiceImpl(repository)
        val trackingService = TrackingServiceImpl(trackingPort)
        val useCase = RefreshTracksUseCase(service, trackingService)

        assertTrue(useCase().isSuccess)
        assertEquals(listOf<AnalyticsEvent>(AnalyticsEvent.CatalogRefreshed), trackingPort.events)

        repository.refreshResult = Result.failure(IOException("Offline"))
        val failure = useCase()
        assertTrue(failure.isFailure)
        assertIs<IOException>(failure.exceptionOrNull())
        assertEquals(1, trackingPort.events.size)
    }

    @Test
    fun `RefreshTracksUseCase returns success when tracking port throws`() = runTest {
        val repository = FakeTrackRepository()
        val useCase = RefreshTracksUseCase(
            TrackServiceImpl(repository),
            TrackingServiceImpl(ThrowingTrackingPort())
        )

        assertTrue(useCase().isSuccess)
    }

    @Test
    fun `ObserveTrackUseCase returns Error for non-positive id without calling repository`() = runTest {
        val repository = FakeTrackRepository()
        val service = TrackServiceImpl(repository)
        val trackingPort = FakeTrackingPort()
        val useCase = ObserveTrackUseCase(service, TrackingServiceImpl(trackingPort))

        useCase(0L).test {
            val state = awaitItem()
            assertIs<ResourceState.Error>(state)
            assertIs<IllegalArgumentException>(state.error)
            awaitComplete()
        }
        assertEquals(0, repository.observeTrackCalls)
        assertEquals(emptyList<AnalyticsEvent>(), trackingPort.events)
    }

    @Test
    fun `ObserveTrackUseCase delegates for valid positive id`() = runTest {
        val track = Track(
            id = 42L,
            albumId = 1L,
            title = "Forty Two",
            imageUrl = "https://example.com/42.png",
            thumbnailUrl = "https://example.com/thumb/42.png"
        )
        val repository = FakeTrackRepository(initial = listOf(track))
        val service = TrackServiceImpl(repository)
        val trackingPort = FakeTrackingPort()
        val useCase = ObserveTrackUseCase(service, TrackingServiceImpl(trackingPort))

        useCase(42L).test {
            val state = awaitItem()
            assertIs<ResourceState.Success<Track>>(state)
            assertEquals(track, state.data)
            cancelAndIgnoreRemainingEvents()
        }
        assertEquals(1, repository.observeTrackCalls)
        assertEquals(listOf<AnalyticsEvent>(AnalyticsEvent.TrackSelected(42L)), trackingPort.events)
    }

    @Test
    fun `SetTrackFavoriteUseCase validates id, updates favorite, and tracks FavoriteToggled`() = runTest {
        val track = Track(
            id = 7L,
            albumId = 1L,
            title = "Seven",
            imageUrl = "https://example.com/7.png",
            thumbnailUrl = "https://example.com/thumb/7.png",
            isFavorite = false
        )
        val repository = FakeTrackRepository(initial = listOf(track))
        val trackingPort = FakeTrackingPort()
        val service = TrackServiceImpl(repository)
        val trackingService = TrackingServiceImpl(trackingPort)
        val useCase = SetTrackFavoriteUseCase(service, trackingService)

        val invalid = useCase(-1L, true)
        assertTrue(invalid.isFailure)
        assertIs<IllegalArgumentException>(invalid.exceptionOrNull())

        val valid = useCase(7L, true)
        assertTrue(valid.isSuccess)
        assertEquals(true, repository.tracks.value.single().isFavorite)
        assertEquals(listOf<AnalyticsEvent>(AnalyticsEvent.FavoriteToggled(7L, true)), trackingPort.events)
    }

    @Test
    fun `SetTrackFavoriteUseCase returns success when tracking port throws`() = runTest {
        val track = Track(
            id = 7L,
            albumId = 1L,
            title = "Seven",
            imageUrl = "https://example.com/7.png",
            thumbnailUrl = "https://example.com/thumb/7.png"
        )
        val repository = FakeTrackRepository(initial = listOf(track))
        val useCase = SetTrackFavoriteUseCase(
            TrackServiceImpl(repository),
            TrackingServiceImpl(ThrowingTrackingPort())
        )

        val result = useCase(7L, true)

        assertTrue(result.isSuccess)
        assertEquals(true, repository.tracks.value.single().isFavorite)
    }

    private class FakeTrackRepository(
        initial: List<Track> = emptyList()
    ) : TrackRepositoryPort {
        val tracks = MutableStateFlow(initial)
        var refreshResult: Result<Unit> = Result.success(Unit)
        var observeTrackCalls = 0
        var observeTracksCalls = 0
        var observeFavoriteTracksCalls = 0

        override fun observeTracks(): Flow<PagingData<Track>> {
            observeTracksCalls++
            return flowOf(PagingData.from(tracks.value))
        }

        override fun observeFavoriteTracks(): Flow<PagingData<Track>> {
            observeFavoriteTracksCalls++
            return flowOf(PagingData.from(tracks.value.filter { it.isFavorite }))
        }

        override fun observeTrack(trackId: Long): Flow<ResourceState<Track>> {
            observeTrackCalls++
            return tracks.map { list ->
                val found = list.find { it.id == trackId }
                if (found != null) ResourceState.Success(found)
                else ResourceState.Error(NoSuchElementException("Not found"))
            }
        }

        override suspend fun refreshCatalog(): Result<Unit> = refreshResult

        override suspend fun setFavorite(trackId: Long, isFavorite: Boolean): Result<Unit> {
            tracks.value = tracks.value.map {
                if (it.id == trackId) it.copy(isFavorite = isFavorite) else it
            }
            return Result.success(Unit)
        }
    }

    private class FakeTrackingPort : TrackingPort {
        val events = mutableListOf<AnalyticsEvent>()
        override fun track(event: AnalyticsEvent) {
            events.add(event)
        }
    }

    private class ThrowingTrackingPort : TrackingPort {
        override fun track(event: AnalyticsEvent) {
            throw IllegalStateException("Analytics unavailable")
        }
    }
}
