/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation3.runtime.NavKey
import androidx.paging.PagingData
import app.cash.turbine.test
import fr.leboncoin.androidrecruitmenttestapp.application.albums.ObserveFavoriteTracksUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.ObserveTracksUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.RefreshTracksUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.SetTrackFavoriteUseCase
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.TrackRepositoryPort
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.service.TrackServiceImpl
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.spi.TrackingPort
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.service.TrackingServiceImpl
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListEffect
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListError
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListFilter
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListSyncState
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.navigation.Navigator
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestWatcher
import org.junit.runner.Description
import java.io.IOException
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class TrackListViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `default filter is All and queries all tracks`() = runTest {
        val repository = FakeTrackRepository()
        val viewModel = createViewModel(repository)

        viewModel.uiState.test {
            val state = awaitItem()
            assertEquals(TrackListFilter.All, state.selectedFilter)
            state.tracks.test {
                awaitItem()
                cancelAndIgnoreRemainingEvents()
            }
            cancelAndIgnoreRemainingEvents()
        }
        assertEquals(1, repository.observeTracksCalls)
        assertEquals(0, repository.observeFavoriteTracksCalls)
    }

    @Test
    fun `onFilterSelected Favorites re-queries favorite tracks and updates uiState`() = runTest {
        val repository = FakeTrackRepository()
        val viewModel = createViewModel(repository)

        viewModel.uiState.test {
            val initial = awaitItem()
            initial.tracks.test {
                awaitItem()
                cancelAndIgnoreRemainingEvents()
            }
            viewModel.onFilterSelected(TrackListFilter.Favorites)
            advanceUntilIdle()

            val updated = expectMostRecentItem()
            assertEquals(TrackListFilter.Favorites, updated.selectedFilter)
            updated.tracks.test {
                awaitItem()
                cancelAndIgnoreRemainingEvents()
            }
            cancelAndIgnoreRemainingEvents()
        }
        assertEquals(1, repository.observeTracksCalls)
        assertEquals(1, repository.observeFavoriteTracksCalls)
    }

    @Test
    fun `initialFilter is applied when injected`() = runTest {
        val repository = FakeTrackRepository()
        val viewModel = createViewModel(repository, initialFilter = TrackListFilter.Favorites)

        viewModel.uiState.test {
            val state = awaitItem()
            assertEquals(TrackListFilter.Favorites, state.selectedFilter)
            state.tracks.test {
                awaitItem()
                cancelAndIgnoreRemainingEvents()
            }
            cancelAndIgnoreRemainingEvents()
        }
        assertEquals(0, repository.observeTracksCalls)
        assertEquals(1, repository.observeFavoriteTracksCalls)
    }

    @Test
    fun `refresh success emits Idle and refresh failure emits Stale`() = runTest {
        val repository = FakeTrackRepository()
        val viewModel = createViewModel(repository)

        viewModel.uiState.test {
            advanceUntilIdle()
            assertEquals(TrackListSyncState.Idle, expectMostRecentItem().syncState)

            repository.refreshResult = Result.failure(IOException("Network unavailable"))
            viewModel.onRefresh()
            advanceUntilIdle()
            assertEquals(
                TrackListSyncState.Stale(TrackListError.CatalogRefreshFailed),
                expectMostRecentItem().syncState
            )
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `favorite update failure emits FavoriteUpdateFailed effect and leaves syncState unchanged`() = runTest {
        val repository = FakeTrackRepository()
        val viewModel = createViewModel(repository)
        advanceUntilIdle()

        viewModel.uiState.test {
            advanceUntilIdle()
            assertEquals(TrackListSyncState.Idle, expectMostRecentItem().syncState)

            viewModel.effects.test {
                viewModel.onToggleFavorite(-1L, true)
                advanceUntilIdle()
                assertEquals(TrackListEffect.FavoriteUpdateFailed, awaitItem())
                cancelAndIgnoreRemainingEvents()
            }

            assertEquals(TrackListSyncState.Idle, viewModel.uiState.value.syncState)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `two rapid refresh calls cancel the first and only latest determines final state`() = runTest {
        val firstGate = CompletableDeferred<Result<Unit>>()
        val secondGate = CompletableDeferred<Result<Unit>>()
        var callCount = 0
        val repository = FakeTrackRepository(
            onRefresh = {
                callCount++
                if (callCount == 1) firstGate.await() else secondGate.await()
            }
        )
        val viewModel = createViewModel(repository)

        viewModel.uiState.test {
            advanceUntilIdle()
            viewModel.onRefresh()
            advanceUntilIdle()

            secondGate.complete(Result.success(Unit))
            firstGate.complete(Result.failure(IOException("Stale first call")))
            advanceUntilIdle()

            assertEquals(TrackListSyncState.Idle, expectMostRecentItem().syncState)
            cancelAndIgnoreRemainingEvents()
        }
    }

    private fun createViewModel(
        repository: FakeTrackRepository,
        tracking: FakeTrackingPort = FakeTrackingPort(),
        initialFilter: TrackListFilter = TrackListFilter.All
    ): TrackListViewModel {
        val service = TrackServiceImpl(repository)
        val trackingService = TrackingServiceImpl(tracking)
        return TrackListViewModel(
            initialFilter = initialFilter,
            observeTracksUseCase = ObserveTracksUseCase(service, trackingService),
            observeFavoriteTracksUseCase = ObserveFavoriteTracksUseCase(service, trackingService),
            refreshTracksUseCase = RefreshTracksUseCase(service, trackingService),
            setTrackFavoriteUseCase = SetTrackFavoriteUseCase(service, trackingService),
            mapper = TrackListPresenterMapper(),
            navigator = FakeNavigator()
        )
    }

    class MainDispatcherRule(
        private val dispatcher: TestDispatcher = StandardTestDispatcher()
    ) : TestWatcher() {
        override fun starting(description: Description) {
            Dispatchers.setMain(dispatcher)
        }

        override fun finished(description: Description) {
            Dispatchers.resetMain()
        }
    }

    private class FakeNavigator : Navigator {
        override val backStack: SnapshotStateList<NavKey> = mutableStateListOf(TrackListDestination())
        override val currentDestination: NavKey get() = backStack.last()
        override fun navigateTo(destination: NavKey) {
            backStack.add(destination)
        }
        override fun goBack() {
            if (backStack.size > 1) backStack.removeAt(backStack.lastIndex)
        }
    }

    private class FakeTrackRepository(
        initial: List<Track> = emptyList(),
        private val onRefresh: (suspend () -> Result<Unit>)? = null
    ) : TrackRepositoryPort {
        val tracks = MutableStateFlow(initial)
        var refreshResult: Result<Unit> = Result.success(Unit)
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

        override fun observeTrack(trackId: Long): Flow<ResourceState<Track>> =
            tracks.map { list ->
                list.find { it.id == trackId }?.let { ResourceState.Success(it) }
                    ?: ResourceState.NotFound
            }

        override suspend fun refreshCatalog(): Result<Unit> {
            return onRefresh?.invoke() ?: refreshResult
        }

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
}
