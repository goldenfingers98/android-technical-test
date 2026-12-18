package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail

import androidx.paging.PagingData
import app.cash.turbine.test
import fr.leboncoin.androidrecruitmenttestapp.application.albums.ObserveAlbumUseCase
import fr.leboncoin.androidrecruitmenttestapp.application.albums.SetAlbumFavoriteUseCase
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.AlbumRepositoryPort
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.service.AlbumServiceImpl
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.spi.TrackingPort
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.service.TrackingServiceImpl
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.AlbumDetailError
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.AlbumDetailUiState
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
class AlbumDetailViewModelTest {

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
    fun `valid albumId emits Content without calling refreshCatalog`() = runTest {
        val album = Album(
            id = 10L,
            albumGroupingId = 2L,
            title = "Detail Album",
            imageUrl = "https://example.com/10.png",
            thumbnailUrl = "https://example.com/thumb/10.png",
            isFavorite = false
        )
        val repository = FakeAlbumRepository(initial = listOf(album))
        val viewModel = createViewModel(albumId = 10L, repository = repository)

        advanceUntilIdle()

        assertEquals(0, repository.refreshCalls)
        viewModel.uiState.test {
            val state = awaitItem()
            assertIs<AlbumDetailUiState.Content>(state)
            assertEquals(10L, state.album.id)
            assertEquals("Detail Album", state.album.title)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `missing albumId emits NotFound`() = runTest {
        val repository = FakeAlbumRepository()
        val viewModel = createViewModel(albumId = 999L, repository = repository)

        advanceUntilIdle()

        viewModel.uiState.test {
            assertEquals(AlbumDetailUiState.NotFound, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `onToggleFavorite updates state and emits analytics, or sets actionError on failure`() = runTest {
        val album = Album(
            id = 5L,
            albumGroupingId = 1L,
            title = "Fav Album",
            imageUrl = "https://example.com/5.png",
            thumbnailUrl = "https://example.com/thumb/5.png",
            isFavorite = false
        )
        val repository = FakeAlbumRepository(initial = listOf(album))
        val tracking = FakeTrackingPort()
        val viewModel = createViewModel(albumId = 5L, repository = repository, tracking = tracking)
        advanceUntilIdle()

        viewModel.onToggleFavorite(true)
        advanceUntilIdle()

        viewModel.uiState.test {
            val state = awaitItem()
            assertIs<AlbumDetailUiState.Content>(state)
            assertTrue(state.album.isFavorite)
            cancelAndIgnoreRemainingEvents()
        }
        assertTrue(tracking.events.contains(AnalyticsEvent.FavoriteToggled(5L, true)))

        repository.favoriteResult = Result.failure(IllegalStateException("DB error"))
        viewModel.onToggleFavorite(false)
        advanceUntilIdle()

        viewModel.uiState.test {
            val state = awaitItem()
            assertIs<AlbumDetailUiState.Content>(state)
            assertEquals(AlbumDetailError.FavoriteUpdateFailed, state.actionError)
            cancelAndIgnoreRemainingEvents()
        }
    }

    private fun createViewModel(
        albumId: Long,
        repository: FakeAlbumRepository,
        tracking: FakeTrackingPort = FakeTrackingPort()
    ): AlbumDetailViewModel {
        val service = AlbumServiceImpl(repository)
        val trackingService = TrackingServiceImpl(tracking)
        return AlbumDetailViewModel(
            albumId = albumId,
            observeAlbumUseCase = ObserveAlbumUseCase(service),
            setAlbumFavoriteUseCase = SetAlbumFavoriteUseCase(service, trackingService),
            mapper = AlbumDetailPresenterMapper()
        )
    }

    private class FakeAlbumRepository(
        initial: List<Album> = emptyList()
    ) : AlbumRepositoryPort {
        val albums = MutableStateFlow(initial)
        var refreshCalls = 0
        var favoriteResult: Result<Unit> = Result.success(Unit)

        override fun observeAlbums(favoritesOnly: Boolean): Flow<PagingData<Album>> = emptyFlow()

        override fun observeAlbum(albumId: Long): Flow<ResourceState<Album>> =
            albums.map { list ->
                list.find { it.id == albumId }?.let { ResourceState.Success(it) }
                    ?: ResourceState.NotFound
            }

        override suspend fun refreshCatalog(): Result<Unit> {
            refreshCalls++
            return Result.success(Unit)
        }

        override suspend fun setFavorite(albumId: Long, isFavorite: Boolean): Result<Unit> {
            if (favoriteResult.isFailure) return favoriteResult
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
