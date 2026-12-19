/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail

import androidx.paging.PagingData
import app.cash.turbine.test
import fr.leboncoin.androidrecruitmenttestapp.application.albums.ObserveTrackUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.SetTrackFavoriteUseCase
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.TrackRepositoryPort
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.service.TrackServiceImpl
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.spi.TrackingPort
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.service.TrackingServiceImpl
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.TrackDetailError
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.TrackDetailUiState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class TrackDetailViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `valid trackId emits Content without calling refreshCatalog`() = runTest {
        val track = Track(
            id = 10L,
            albumId = 2L,
            title = "Detail Track",
            imageUrl = "https://example.com/10.png",
            thumbnailUrl = "https://example.com/thumb/10.png",
            isFavorite = false
        )
        val repository = FakeAlbumRepository(initial = listOf(track))
        val viewModel = createViewModel(trackId = 10L, repository = repository)

        advanceUntilIdle()

        assertEquals(0, repository.refreshCalls)
        viewModel.uiState.test {
            val state = awaitItem()
            assertIs<TrackDetailUiState.Content>(state)
            assertEquals("10", state.track.id)
            assertEquals("Detail Track", state.track.title)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `missing trackId emits NotFound`() = runTest {
        val repository = FakeAlbumRepository()
        val viewModel = createViewModel(trackId = 999L, repository = repository)

        advanceUntilIdle()

        viewModel.uiState.test {
            assertEquals(TrackDetailUiState.NotFound, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `onToggleFavorite updates state and emits analytics, or sets actionError on failure`() = runTest {
        val track = Track(
            id = 5L,
            albumId = 1L,
            title = "Fav Track",
            imageUrl = "https://example.com/5.png",
            thumbnailUrl = "https://example.com/thumb/5.png",
            isFavorite = false
        )
        val repository = FakeAlbumRepository(initial = listOf(track))
        val tracking = FakeTrackingPort()
        val viewModel = createViewModel(trackId = 5L, repository = repository, tracking = tracking)
        advanceUntilIdle()

        viewModel.onToggleFavorite(true)
        advanceUntilIdle()

        viewModel.uiState.test {
            val state = awaitItem()
            assertIs<TrackDetailUiState.Content>(state)
            assertTrue(state.track.isFavorite)
            cancelAndIgnoreRemainingEvents()
        }
        assertTrue(tracking.events.contains(AnalyticsEvent.FavoriteToggled(5L, true)))

        repository.favoriteResult = Result.failure(IllegalStateException("DB error"))
        viewModel.onToggleFavorite(false)
        advanceUntilIdle()

        viewModel.uiState.test {
            val state = awaitItem()
            assertIs<TrackDetailUiState.Content>(state)
            assertEquals(TrackDetailError.FavoriteUpdateFailed, state.actionError)
            cancelAndIgnoreRemainingEvents()
        }
    }

    private fun createViewModel(
        trackId: Long,
        repository: FakeAlbumRepository,
        tracking: FakeTrackingPort = FakeTrackingPort()
    ): TrackDetailViewModel {
        val service = TrackServiceImpl(repository)
        val trackingService = TrackingServiceImpl(tracking)
        return TrackDetailViewModel(
            trackId = trackId,
            observeAlbumUseCase = ObserveTrackUseCase(service, trackingService),
            setAlbumFavoriteUseCase = SetTrackFavoriteUseCase(service, trackingService),
            mapper = TrackDetailPresenterMapper()
        )
    }

    private class FakeAlbumRepository(
        initial: List<Track> = emptyList()
    ) : TrackRepositoryPort {
        val tracks = MutableStateFlow(initial)
        var refreshCalls = 0
        var favoriteResult: Result<Unit> = Result.success(Unit)

        override fun observeTracks(): Flow<PagingData<Track>> = emptyFlow()

        override fun observeFavoriteTracks(): Flow<PagingData<Track>> = emptyFlow()

        override fun observeTrack(trackId: Long): Flow<ResourceState<Track>> =
            tracks.map { list ->
                list.find { it.id == trackId }?.let { ResourceState.Success(it) }
                    ?: ResourceState.NotFound
            }

        override suspend fun refreshCatalog(): Result<Unit> {
            refreshCalls++
            return Result.success(Unit)
        }

        override suspend fun setFavorite(albumId: Long, isFavorite: Boolean): Result<Unit> {
            if (favoriteResult.isFailure) return favoriteResult
            tracks.value = tracks.value.map {
                if (it.id == albumId) it.copy(isFavorite = isFavorite) else it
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
}
