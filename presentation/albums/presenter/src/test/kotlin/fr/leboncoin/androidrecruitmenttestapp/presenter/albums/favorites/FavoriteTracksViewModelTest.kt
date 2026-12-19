/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.favorites

import androidx.compose.runtime.mutableStateListOf
import androidx.navigation3.runtime.NavKey
import androidx.paging.PagingData
import app.cash.turbine.test
import fr.leboncoin.androidrecruitmenttestapp.application.albums.ObserveFavoriteTracksUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.SetTrackFavoriteUseCase
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.TrackRepositoryPort
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.service.TrackServiceImpl
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.spi.TrackingPort
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.service.TrackingServiceImpl
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list.TrackListPresenterMapper
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListEffect
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListSyncState
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.navigation.Navigator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.flowOf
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
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class FavoriteTracksViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `initial paging flow observes only favorite tracks`() = runTest {
        val repository = FakeTrackRepository()
        val service = TrackServiceImpl(repository)
        val trackingService = TrackingServiceImpl(FakeTrackingPort())
        val viewModel = FavoriteTracksViewModel(
            observeFavoriteTracksUseCase = ObserveFavoriteTracksUseCase(service, trackingService),
            setTrackFavoriteUseCase = SetTrackFavoriteUseCase(service, trackingService),
            mapper = TrackListPresenterMapper(),
            navigator = FakeNavigator()
        )

        viewModel.uiState.value.tracks.test {
            awaitItem()
            cancelAndIgnoreRemainingEvents()
        }

        assertEquals(0, repository.observeTracksCalls)
        assertEquals(1, repository.observeFavoriteTracksCalls)
    }

    @Test
    fun `favorite update failure leaves sync state unchanged`() = runTest {
        val repository = FakeTrackRepository().apply {
            setFavoriteResult = Result.failure(IllegalStateException("Database unavailable"))
        }
        val service = TrackServiceImpl(repository)
        val trackingService = TrackingServiceImpl(FakeTrackingPort())
        val viewModel = FavoriteTracksViewModel(
            observeFavoriteTracksUseCase = ObserveFavoriteTracksUseCase(service, trackingService),
            setTrackFavoriteUseCase = SetTrackFavoriteUseCase(service, trackingService),
            mapper = TrackListPresenterMapper(),
            navigator = FakeNavigator()
        )

        viewModel.effects.test {
            viewModel.onToggleFavorite(trackId = 42L, isFavorite = false)
            advanceUntilIdle()

            assertEquals(TrackListEffect.FavoriteUpdateFailed, awaitItem())
            assertEquals(TrackListSyncState.Idle, viewModel.uiState.value.syncState)
            cancelAndIgnoreRemainingEvents()
        }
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
        override val backStack = mutableStateListOf<NavKey>(FavoriteTracksDestination)
        override val currentDestination: NavKey get() = backStack.last()
        override fun navigateTo(destination: NavKey) = Unit
        override fun goBack() = Unit
    }

    private class FakeTrackRepository : TrackRepositoryPort {
        var observeTracksCalls = 0
        var observeFavoriteTracksCalls = 0
        var setFavoriteResult: Result<Unit> = Result.success(Unit)

        override fun observeTracks(): Flow<PagingData<Track>> {
            observeTracksCalls++
            return flowOf(PagingData.empty())
        }

        override fun observeFavoriteTracks(): Flow<PagingData<Track>> {
            observeFavoriteTracksCalls++
            return flowOf(PagingData.empty())
        }

        override fun observeTrack(trackId: Long): Flow<ResourceState<Track>> = emptyFlow()

        override suspend fun refreshCatalog(): Result<Unit> = Result.success(Unit)

        override suspend fun setFavorite(trackId: Long, isFavorite: Boolean): Result<Unit> =
            setFavoriteResult
    }

    private class FakeTrackingPort : TrackingPort {
        override fun track(event: AnalyticsEvent) = Unit
    }
}
