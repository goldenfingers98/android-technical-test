package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.repository

import androidx.paging.PagingData
import androidx.paging.testing.asSnapshot
import app.cash.turbine.test
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.local.AlbumLocalDataSource
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.datasource.remote.AlbumRemoteDataSource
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

class AlbumRepositoryAdapterTest {

    @Test
    fun `refreshCatalog populates local cache and records refresh timestamp`() = runTest {
        val local = FakeAlbumLocalDataSource()
        val remote = FakeAlbumRemoteDataSource {
            listOf(album(1L, 1L, "First"), album(2L, 1L, "Second"))
        }
        val repository = AlbumRepositoryAdapter(local, remote)

        val result = repository.refreshCatalog()

        assertTrue(result.isSuccess)
        assertNotNull(local.lastSuccessfulRefreshEpochMs())
        val snapshot = repository.observeAlbums().asSnapshot()
        assertEquals(listOf(1L, 2L), snapshot.map { it.id })
    }

    @Test
    fun `refreshCatalog failure with stale cache preserves cached rows`() = runTest {
        val local = FakeAlbumLocalDataSource(
            initial = listOf(album(1L, 1L, "Cached", isFavorite = true))
        )
        val remote = FakeAlbumRemoteDataSource { throw IOException("Network down") }
        val repository = AlbumRepositoryAdapter(local, remote)

        val result = repository.refreshCatalog()

        assertTrue(result.isFailure)
        val snapshot = repository.observeAlbums().asSnapshot()
        assertEquals(listOf(1L), snapshot.map { it.id })
        assertTrue(snapshot.single().isFavorite)
    }

    @Test
    fun `refreshCatalog failure with empty cache returns failure`() = runTest {
        val local = FakeAlbumLocalDataSource()
        val remote = FakeAlbumRemoteDataSource { throw IOException("Offline") }
        val repository = AlbumRepositoryAdapter(local, remote)

        val result = repository.refreshCatalog()

        assertTrue(result.isFailure)
        val snapshot = repository.observeAlbums().asSnapshot()
        assertTrue(snapshot.isEmpty())
    }

    @Test
    fun `refreshCatalog preserves retained favorites and deletes absent rows even if favorited`() = runTest {
        val local = FakeAlbumLocalDataSource(
            initial = listOf(
                album(1L, 1L, "Keep Fav", isFavorite = true),
                album(2L, 1L, "Absent Fav", isFavorite = true)
            )
        )
        val remote = FakeAlbumRemoteDataSource {
            listOf(album(1L, 1L, "Keep Fav Updated"), album(3L, 2L, "New"))
        }
        val repository = AlbumRepositoryAdapter(local, remote)

        val result = repository.refreshCatalog()

        assertTrue(result.isSuccess)
        val snapshot = repository.observeAlbums().asSnapshot()
        assertEquals(listOf(1L, 3L), snapshot.map { it.id })
        assertTrue(snapshot.first { it.id == 1L }.isFavorite)
        assertFalse(snapshot.first { it.id == 3L }.isFavorite)
    }

    @Test
    fun `refreshCatalog mapping failure does not corrupt existing cache`() = runTest {
        val local = FakeAlbumLocalDataSource(
            initial = listOf(album(1L, 1L, "Valid Cached"))
        )
        val remote = FakeAlbumRemoteDataSource {
            throw IllegalArgumentException("Malformed DTO")
        }
        val repository = AlbumRepositoryAdapter(local, remote)

        val result = repository.refreshCatalog()

        assertTrue(result.isFailure)
        val snapshot = repository.observeAlbums().asSnapshot()
        assertEquals(listOf(1L), snapshot.map { it.id })
    }

    @Test
    fun `observeAlbum emits Loading then Success or Error`() = runTest {
        val local = FakeAlbumLocalDataSource(initial = listOf(album(5L, 1L, "Five")))
        val remote = FakeAlbumRemoteDataSource { emptyList() }
        val repository = AlbumRepositoryAdapter(local, remote)

        repository.observeAlbum(5L).test {
            assertEquals(ResourceState.Loading, awaitItem())
            val state = awaitItem()
            assertTrue(state is ResourceState.Success && state.data.title == "Five")
            cancelAndIgnoreRemainingEvents()
        }

        repository.observeAlbum(99L).test {
            assertEquals(ResourceState.Loading, awaitItem())
            assertTrue(awaitItem() is ResourceState.Error)
            cancelAndIgnoreRemainingEvents()
        }
    }

    private fun album(id: Long, groupingId: Long, title: String, isFavorite: Boolean = false) = Album(
        id = id,
        albumGroupingId = groupingId,
        title = title,
        imageUrl = "https://example.com/$id.png",
        thumbnailUrl = "https://example.com/thumb/$id.png",
        isFavorite = isFavorite
    )

    private class FakeAlbumRemoteDataSource(
        private val onFetch: suspend () -> List<Album>
    ) : AlbumRemoteDataSource {
        override suspend fun fetchCatalog(): List<Album> = onFetch()

        override fun fetchAlbums(): Flow<PagingData<Album>> = flow {
            emit(PagingData.from(fetchCatalog()))
        }
    }

    private class FakeAlbumLocalDataSource(
        initial: List<Album> = emptyList()
    ) : AlbumLocalDataSource {
        private val albumsFlow = MutableStateFlow(initial)
        private var lastRefreshMs: Long? = null

        override fun fetchAlbums(): Flow<PagingData<Album>> = observePagedAlbums()

        override fun observePagedAlbums(favoritesOnly: Boolean): Flow<PagingData<Album>> {
            return albumsFlow.take(1).map { list ->
                val filtered = if (favoritesOnly) list.filter { it.isFavorite } else list
                PagingData.from(filtered)
            }
        }

        override fun observeAlbum(id: Long): Flow<Album?> {
            return albumsFlow.map { list -> list.find { it.id == id } }
        }

        override suspend fun setFavorite(id: Long, isFavorite: Boolean) {
            albumsFlow.value = albumsFlow.value.map {
                if (it.id == id) it.copy(isFavorite = isFavorite) else it
            }
        }

        override suspend fun replaceCatalogPreservingFavorites(items: List<Album>) {
            val favoriteIds = albumsFlow.value.filter { it.isFavorite }.map { it.id }.toSet()
            albumsFlow.value = items.map { it.copy(isFavorite = it.id in favoriteIds) }
        }

        override suspend fun lastSuccessfulRefreshEpochMs(): Long? = lastRefreshMs

        override suspend fun markRefreshSuccess(epochMs: Long) {
            lastRefreshMs = epochMs
        }
    }
}
