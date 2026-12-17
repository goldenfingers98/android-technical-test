package fr.leboncoin.androidrecruitmenttestapp.application.albums

import androidx.paging.PagingData
import app.cash.turbine.test
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.analytics.AlbumAnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.AlbumRepositoryPort
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.AnalyticsPort
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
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
    fun `ObserveAlbumsUseCase delegates to repository`() = runTest {
        val repository = FakeAlbumRepository()
        val useCase = ObserveAlbumsUseCase(repository)

        useCase().test {
            awaitItem()
            awaitComplete()
        }
    }

    @Test
    fun `RefreshAlbumsUseCase propagates success and failure`() = runTest {
        val repository = FakeAlbumRepository()
        val useCase = RefreshAlbumsUseCase(repository)

        assertTrue(useCase().isSuccess)

        repository.refreshResult = Result.failure(IOException("Offline"))
        val failure = useCase()
        assertTrue(failure.isFailure)
        assertIs<IOException>(failure.exceptionOrNull())
    }

    @Test
    fun `ObserveAlbumUseCase returns Error for non-positive id without calling repository`() = runTest {
        val repository = FakeAlbumRepository()
        val useCase = ObserveAlbumUseCase(repository)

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
        val useCase = ObserveAlbumUseCase(repository)

        useCase(42L).test {
            val state = awaitItem()
            assertIs<ResourceState.Success<Album>>(state)
            assertEquals(album, state.data)
            cancelAndIgnoreRemainingEvents()
        }
        assertEquals(1, repository.observeAlbumCalls)
    }

    @Test
    fun `SetAlbumFavoriteUseCase validates id and propagates favorite update`() = runTest {
        val album = Album(
            id = 7L,
            albumGroupingId = 1L,
            title = "Seven",
            imageUrl = "https://example.com/7.png",
            thumbnailUrl = "https://example.com/thumb/7.png",
            isFavorite = false
        )
        val repository = FakeAlbumRepository(initial = listOf(album))
        val useCase = SetAlbumFavoriteUseCase(repository)

        val invalid = useCase(-1L, true)
        assertTrue(invalid.isFailure)
        assertIs<IllegalArgumentException>(invalid.exceptionOrNull())

        val valid = useCase(7L, true)
        assertTrue(valid.isSuccess)
        assertEquals(true, repository.albums.value.single().isFavorite)
    }

    @Test
    fun `TrackAlbumAnalyticsEventUseCase forwards events to AnalyticsPort`() {
        val analyticsPort = FakeAnalyticsPort()
        val useCase = TrackAlbumAnalyticsEventUseCase(analyticsPort)

        useCase(AlbumAnalyticsEvent.CatalogViewed)
        useCase(AlbumAnalyticsEvent.FavoriteToggled(albumId = 3L, isFavorite = true))

        assertEquals(
            listOf(
                AlbumAnalyticsEvent.CatalogViewed,
                AlbumAnalyticsEvent.FavoriteToggled(albumId = 3L, isFavorite = true)
            ),
            analyticsPort.events
        )
    }

    private class FakeAlbumRepository(
        initial: List<Album> = emptyList()
    ) : AlbumRepositoryPort {
        val albums = MutableStateFlow(initial)
        var refreshResult: Result<Unit> = Result.success(Unit)
        var observeAlbumCalls = 0

        override fun observeAlbums(): Flow<PagingData<Album>> = flowOf(PagingData.from(albums.value))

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

    private class FakeAnalyticsPort : AnalyticsPort {
        val events = mutableListOf<AlbumAnalyticsEvent>()
        override fun track(event: AlbumAnalyticsEvent) {
            events.add(event)
        }
    }
}
