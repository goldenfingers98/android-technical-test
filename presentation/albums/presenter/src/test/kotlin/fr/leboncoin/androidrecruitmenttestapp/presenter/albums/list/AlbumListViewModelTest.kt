package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.SavedStateHandle
import androidx.navigation3.runtime.NavKey
import androidx.paging.PagingData
import app.cash.turbine.test
import fr.leboncoin.androidrecruitmenttestapp.application.albums.ObserveAlbumsUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.RefreshAlbumsUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.SetAlbumFavoriteUseCase
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.AlbumRepositoryPort
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.service.AlbumServiceImpl
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.spi.TrackingPort
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.service.TrackingServiceImpl
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumFilter
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListEffect
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListError
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListSyncState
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
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class AlbumListViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `default filter is All and queries repository with favoritesOnly false`() = runTest {
        val repository = FakeAlbumRepository()
        val viewModel = createViewModel(repository)

        viewModel.uiState.test {
            val state = awaitItem()
            assertEquals(AlbumFilter.All, state.selectedFilter)
            state.albums.test {
                awaitItem()
                cancelAndIgnoreRemainingEvents()
            }
            cancelAndIgnoreRemainingEvents()
        }
        assertEquals(listOf(false), repository.observedFavoritesOnlyArgs.take(1))
    }

    @Test
    fun `onFilterSelected Favorites re-queries with favoritesOnly true and updates uiState`() = runTest {
        val repository = FakeAlbumRepository()
        val viewModel = createViewModel(repository)

        viewModel.uiState.test {
            awaitItem()
            viewModel.onFilterSelected(AlbumFilter.Favorites)
            advanceUntilIdle()

            val updated = expectMostRecentItem()
            assertEquals(AlbumFilter.Favorites, updated.selectedFilter)
            updated.albums.test {
                awaitItem()
                cancelAndIgnoreRemainingEvents()
            }
            cancelAndIgnoreRemainingEvents()
        }
        assertEquals(true, repository.observedFavoritesOnlyArgs.last())
    }

    @Test
    fun `filter is restored from SavedStateHandle`() = runTest {
        val repository = FakeAlbumRepository()
        val savedStateHandle = SavedStateHandle(mapOf("selected_filter" to AlbumFilter.Favorites.name))
        val viewModel = createViewModel(repository, savedStateHandle = savedStateHandle)

        viewModel.uiState.test {
            val state = awaitItem()
            assertEquals(AlbumFilter.Favorites, state.selectedFilter)
            state.albums.test {
                awaitItem()
                cancelAndIgnoreRemainingEvents()
            }
            cancelAndIgnoreRemainingEvents()
        }
        assertEquals(listOf(true), repository.observedFavoritesOnlyArgs.take(1))
    }

    @Test
    fun `refresh success emits Idle and refresh failure emits Stale`() = runTest {
        val repository = FakeAlbumRepository()
        val viewModel = createViewModel(repository)

        viewModel.uiState.test {
            advanceUntilIdle()
            assertEquals(AlbumListSyncState.Idle, expectMostRecentItem().syncState)

            repository.refreshResult = Result.failure(IOException("Network unavailable"))
            viewModel.onRefresh()
            advanceUntilIdle()
            assertEquals(
                AlbumListSyncState.Stale(AlbumListError.CatalogRefreshFailed),
                expectMostRecentItem().syncState
            )
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `favorite update failure emits FavoriteUpdateFailed effect and leaves syncState unchanged`() = runTest {
        val repository = FakeAlbumRepository()
        val viewModel = createViewModel(repository)
        advanceUntilIdle()

        viewModel.uiState.test {
            advanceUntilIdle()
            assertEquals(AlbumListSyncState.Idle, expectMostRecentItem().syncState)

            viewModel.effects.test {
                viewModel.onToggleFavorite(-1L, true)
                advanceUntilIdle()
                assertEquals(AlbumListEffect.FavoriteUpdateFailed, awaitItem())
                cancelAndIgnoreRemainingEvents()
            }

            assertEquals(AlbumListSyncState.Idle, viewModel.uiState.value.syncState)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `two rapid refresh calls cancel the first and only latest determines final state`() = runTest {
        val firstGate = CompletableDeferred<Result<Unit>>()
        val secondGate = CompletableDeferred<Result<Unit>>()
        var callCount = 0
        val repository = FakeAlbumRepository(
            onRefresh = {
                callCount++
                if (callCount == 1) firstGate.await() else secondGate.await()
            }
        )
        val viewModel = createViewModel(repository)

        viewModel.uiState.test {
            advanceUntilIdle()
            // Initial refresh (callCount == 1) is suspended on firstGate.
            // Trigger a second rapid refresh; it cancels the first.
            viewModel.onRefresh()
            advanceUntilIdle()

            secondGate.complete(Result.success(Unit))
            firstGate.complete(Result.failure(IOException("Stale first call")))
            advanceUntilIdle()

            assertEquals(AlbumListSyncState.Idle, expectMostRecentItem().syncState)
            cancelAndIgnoreRemainingEvents()
        }
    }

    private fun createViewModel(
        repository: FakeAlbumRepository,
        tracking: FakeTrackingPort = FakeTrackingPort(),
        savedStateHandle: SavedStateHandle = SavedStateHandle()
    ): AlbumListViewModel {
        val service = AlbumServiceImpl(repository)
        val trackingService = TrackingServiceImpl(tracking)
        return AlbumListViewModel(
            savedStateHandle = savedStateHandle,
            observeAlbumsUseCase = ObserveAlbumsUseCase(service, trackingService),
            refreshAlbumsUseCase = RefreshAlbumsUseCase(service, trackingService),
            setAlbumFavoriteUseCase = SetAlbumFavoriteUseCase(service, trackingService),
            mapper = AlbumListPresenterMapper(),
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
        override val backStack: SnapshotStateList<NavKey> = mutableStateListOf(AlbumListDestination)
        override val currentDestination: NavKey get() = backStack.last()
        override fun navigateTo(destination: NavKey) {
            backStack.add(destination)
        }
        override fun goBack() {
            if (backStack.size > 1) backStack.removeAt(backStack.lastIndex)
        }
    }

    private class FakeAlbumRepository(
        initial: List<Album> = emptyList(),
        private val onRefresh: (suspend () -> Result<Unit>)? = null
    ) : AlbumRepositoryPort {
        val albums = MutableStateFlow(initial)
        var refreshResult: Result<Unit> = Result.success(Unit)
        val observedFavoritesOnlyArgs = mutableListOf<Boolean>()

        override fun observeAlbums(favoritesOnly: Boolean): Flow<PagingData<Album>> {
            observedFavoritesOnlyArgs.add(favoritesOnly)
            return flowOf(
                PagingData.from(
                    if (favoritesOnly) albums.value.filter { it.isFavorite } else albums.value
                )
            )
        }

        override fun observeAlbum(albumId: Long): Flow<ResourceState<Album>> =
            albums.map { list ->
                list.find { it.id == albumId }?.let { ResourceState.Success(it) }
                    ?: ResourceState.NotFound
            }

        override suspend fun refreshCatalog(): Result<Unit> {
            return onRefresh?.invoke() ?: refreshResult
        }

        override suspend fun setFavorite(albumId: Long, isFavorite: Boolean): Result<Unit> {
            albums.value = albums.value.map {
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
