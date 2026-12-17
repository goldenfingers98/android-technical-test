package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list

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
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListError
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListSyncState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import java.io.IOException
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class AlbumListViewModelTest {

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
    fun `init triggers refresh once and emits Idle state on success`() = runTest {
        val repository = FakeAlbumRepository()
        val tracking = FakeTrackingPort()
        val viewModel = createViewModel(repository, tracking)

        advanceUntilIdle()

        assertEquals(1, repository.refreshCalls)
        viewModel.uiState.test {
            assertEquals(AlbumListSyncState.Idle, awaitItem().syncState)
            cancelAndIgnoreRemainingEvents()
        }
        assertEquals(
            listOf(AnalyticsEvent.CatalogViewed, AnalyticsEvent.CatalogRefreshed),
            tracking.events
        )
    }

    @Test
    fun `refresh failure emits Stale state with CatalogRefreshFailed`() = runTest {
        val repository = FakeAlbumRepository().apply {
            refreshResult = Result.failure(IOException("Network unavailable"))
        }
        val viewModel = createViewModel(repository, FakeTrackingPort())

        advanceUntilIdle()

        viewModel.uiState.test {
            assertEquals(
                AlbumListSyncState.Stale(AlbumListError.CatalogRefreshFailed),
                awaitItem().syncState
            )
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `onRetry clears Stale state when subsequent refresh succeeds`() = runTest {
        val repository = FakeAlbumRepository().apply {
            refreshResult = Result.failure(IOException("Timeout"))
        }
        val viewModel = createViewModel(repository, FakeTrackingPort())
        advanceUntilIdle()

        repository.refreshResult = Result.success(Unit)
        viewModel.onRetry()
        advanceUntilIdle()

        assertEquals(2, repository.refreshCalls)
        viewModel.uiState.test {
            assertEquals(AlbumListSyncState.Idle, awaitItem().syncState)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `onToggleFavorite updates repository and emits analytics on success or Error on failure`() = runTest {
        val repository = FakeAlbumRepository(
            initial = listOf(
                Album(
                    id = 1L,
                    albumGroupingId = 1L,
                    title = "Album",
                    imageUrl = "https://example.com/1.png",
                    thumbnailUrl = "https://example.com/thumb/1.png"
                )
            )
        )
        val tracking = FakeTrackingPort()
        val viewModel = createViewModel(repository, tracking)
        advanceUntilIdle()

        viewModel.onToggleFavorite(1L, true)
        advanceUntilIdle()

        assertTrue(repository.albums.value.single().isFavorite)
        assertTrue(tracking.events.contains(AnalyticsEvent.FavoriteToggled(1L, true)))

        viewModel.onToggleFavorite(-1L, true)
        advanceUntilIdle()

        viewModel.uiState.test {
            assertEquals(
                AlbumListSyncState.Error(AlbumListError.FavoriteUpdateFailed),
                awaitItem().syncState
            )
            cancelAndIgnoreRemainingEvents()
        }
    }

    private fun createViewModel(
        repository: FakeAlbumRepository,
        tracking: FakeTrackingPort
    ): AlbumListViewModel {
        val service = AlbumServiceImpl(repository)
        val trackingService = TrackingServiceImpl(tracking)
        return AlbumListViewModel(
            observeAlbumsUseCase = ObserveAlbumsUseCase(service, trackingService),
            refreshAlbumsUseCase = RefreshAlbumsUseCase(service, trackingService),
            setAlbumFavoriteUseCase = SetAlbumFavoriteUseCase(service, trackingService),
            mapper = AlbumListPresenterMapper()
        )
    }

    private class FakeAlbumRepository(
        initial: List<Album> = emptyList()
    ) : AlbumRepositoryPort {
        val albums = MutableStateFlow(initial)
        var refreshResult: Result<Unit> = Result.success(Unit)
        var refreshCalls = 0

        override fun observeAlbums(): Flow<PagingData<Album>> = flowOf(PagingData.from(albums.value))

        override fun observeAlbum(albumId: Long): Flow<ResourceState<Album>> =
            albums.map { list ->
                list.find { it.id == albumId }?.let { ResourceState.Success(it) }
                    ?: ResourceState.NotFound
            }

        override suspend fun refreshCatalog(): Result<Unit> {
            refreshCalls++
            return refreshResult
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
