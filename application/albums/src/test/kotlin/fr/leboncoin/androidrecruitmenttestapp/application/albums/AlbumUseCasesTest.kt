package fr.leboncoin.androidrecruitmenttestapp.application.albums

import androidx.paging.PagingData
import app.cash.turbine.test
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.AlbumRepositoryPort
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.service.AlbumServiceImpl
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

class AlbumUseCasesTest {

    @Test
    fun `ObserveAlbumsUseCase delegates to service and tracks CatalogViewed`() = runTest {
        val trackingPort = FakeTrackingPort()
        val service = AlbumServiceImpl(FakeAlbumRepository())
        val trackingService = TrackingServiceImpl(trackingPort)
        val useCase = ObserveAlbumsUseCase(service, trackingService)

        useCase().test {
            awaitItem()
            awaitComplete()
        }
        assertEquals(listOf<AnalyticsEvent>(AnalyticsEvent.CatalogViewed), trackingPort.events)
    }

    @Test
    fun `RefreshAlbumsUseCase propagates success and failure and tracks CatalogRefreshed on success`() = runTest {
        val repository = FakeAlbumRepository()
        val trackingPort = FakeTrackingPort()
        val service = AlbumServiceImpl(repository)
        val trackingService = TrackingServiceImpl(trackingPort)
        val useCase = RefreshAlbumsUseCase(service, trackingService)

        assertTrue(useCase().isSuccess)
        assertEquals(listOf<AnalyticsEvent>(AnalyticsEvent.CatalogRefreshed), trackingPort.events)

        repository.refreshResult = Result.failure(IOException("Offline"))
        val failure = useCase()
        assertTrue(failure.isFailure)
        assertIs<IOException>(failure.exceptionOrNull())
        assertEquals(1, trackingPort.events.size)
    }

    @Test
    fun `ObserveAlbumUseCase returns Error for non-positive id without calling repository`() = runTest {
        val repository = FakeAlbumRepository()
        val service = AlbumServiceImpl(repository)
        val useCase = ObserveAlbumUseCase(service)

        useCase(0L).test {
            val state = awaitItem()
            assertIs<ResourceState.Error>(state)
            assertIs<IllegalArgumentException>(state.error)
            awaitComplete()
        }
        assertEquals(0, repository.observeAlbumCalls)
    }

    @Test
    fun `ObserveAlbumUseCase delegates for valid positive id`() = runTest {
        val album = Album(
            id = 42L,
            albumGroupingId = 1L,
            title = "Forty Two",
            imageUrl = "https://example.com/42.png",
            thumbnailUrl = "https://example.com/thumb/42.png"
        )
        val repository = FakeAlbumRepository(initial = listOf(album))
        val service = AlbumServiceImpl(repository)
        val useCase = ObserveAlbumUseCase(service)

        useCase(42L).test {
            val state = awaitItem()
            assertIs<ResourceState.Success<Album>>(state)
            assertEquals(album, state.data)
            cancelAndIgnoreRemainingEvents()
        }
        assertEquals(1, repository.observeAlbumCalls)
    }

    @Test
    fun `SetAlbumFavoriteUseCase validates id, updates favorite, and tracks FavoriteToggled`() = runTest {
        val album = Album(
            id = 7L,
            albumGroupingId = 1L,
            title = "Seven",
            imageUrl = "https://example.com/7.png",
            thumbnailUrl = "https://example.com/thumb/7.png",
            isFavorite = false
        )
        val repository = FakeAlbumRepository(initial = listOf(album))
        val trackingPort = FakeTrackingPort()
        val service = AlbumServiceImpl(repository)
        val trackingService = TrackingServiceImpl(trackingPort)
        val useCase = SetAlbumFavoriteUseCase(service, trackingService)

        val invalid = useCase(-1L, true)
        assertTrue(invalid.isFailure)
        assertIs<IllegalArgumentException>(invalid.exceptionOrNull())

        val valid = useCase(7L, true)
        assertTrue(valid.isSuccess)
        assertEquals(true, repository.albums.value.single().isFavorite)
        assertEquals(listOf<AnalyticsEvent>(AnalyticsEvent.FavoriteToggled(7L, true)), trackingPort.events)
    }

    private class FakeAlbumRepository(
        initial: List<Album> = emptyList()
    ) : AlbumRepositoryPort {
        val albums = MutableStateFlow(initial)
        var refreshResult: Result<Unit> = Result.success(Unit)
        var observeAlbumCalls = 0

        override fun observeAlbums(favoritesOnly: Boolean): Flow<PagingData<Album>> =
            flowOf(PagingData.from(if (favoritesOnly) albums.value.filter { it.isFavorite } else albums.value))

        override fun observeAlbum(albumId: Long): Flow<ResourceState<Album>> {
            observeAlbumCalls++
            return albums.map { list ->
                val found = list.find { it.id == albumId }
                if (found != null) ResourceState.Success(found)
                else ResourceState.Error(NoSuchElementException("Not found"))
            }
        }

        override suspend fun refreshCatalog(): Result<Unit> = refreshResult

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
