/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.datasource

import android.content.ContextWrapper
import androidx.paging.testing.asSnapshot
import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import app.cash.turbine.test
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.AlbumsDatabase
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.mapper.TrackLocalMapper
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import java.io.File
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class TrackLocalDataSourceImplTest {

    private lateinit var dbFile: File
    private lateinit var database: AlbumsDatabase
    private lateinit var dataSource: TrackLocalDataSourceImpl

    @BeforeEach
    fun setUp() {
        dbFile = File.createTempFile("albums-test-", ".db")
        database = openDatabase(dbFile)
        dataSource = createDataSource(database)
    }

    @AfterEach
    fun tearDown() {
        database.close()
        dbFile.delete()
    }

    @Test
    fun `observePagedTracks returns deterministic groupingId then id ordering`() = runTest {
        val tracks = listOf(
            track(id = 3L, groupingId = 2L, title = "B3"),
            track(id = 2L, groupingId = 1L, title = "A2"),
            track(id = 1L, groupingId = 1L, title = "A1"),
            track(id = 4L, groupingId = 2L, title = "B4")
        )

        dataSource.replaceCatalogPreservingFavorites(tracks)

        val snapshot = dataSource.observePagedTracks().asSnapshot()
        assertEquals(listOf(1L, 2L, 3L, 4L), snapshot.map { it.id })
    }

    @Test
    fun `replaceCatalogPreservingFavorites preserves retained favorites and deletes absent rows`() = runTest {
        dataSource.replaceCatalogPreservingFavorites(
            listOf(
                track(id = 1L, groupingId = 1L, title = "Keep Fav"),
                track(id = 2L, groupingId = 1L, title = "Delete Fav"),
                track(id = 3L, groupingId = 1L, title = "Keep NonFav")
            )
        )
        dataSource.setFavorite(id = 1L, isFavorite = true)
        dataSource.setFavorite(id = 2L, isFavorite = true)

        dataSource.replaceCatalogPreservingFavorites(
            listOf(
                track(id = 1L, groupingId = 1L, title = "Keep Fav Updated"),
                track(id = 3L, groupingId = 1L, title = "Keep NonFav"),
                track(id = 4L, groupingId = 2L, title = "New Album")
            )
        )

        val snapshot = dataSource.observePagedTracks().asSnapshot()
        assertEquals(listOf(1L, 3L, 4L), snapshot.map { it.id })
        assertTrue(snapshot.first { it.id == 1L }.isFavorite)
        assertEquals("Keep Fav Updated", snapshot.first { it.id == 1L }.title)
        assertFalse(snapshot.first { it.id == 3L }.isFavorite)
        assertFalse(snapshot.first { it.id == 4L }.isFavorite)

        dataSource.observeTrack(2L).test {
            assertNull(awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `replaceCatalogPreservingFavorites with empty catalog deletes all rows including favorites`() =
        runTest {
            dataSource.replaceCatalogPreservingFavorites(
                listOf(
                    track(id = 1L, groupingId = 1L, title = "Favorite"),
                    track(id = 2L, groupingId = 1L, title = "Not Favorite")
                )
            )
            dataSource.setFavorite(id = 1L, isFavorite = true)

            dataSource.replaceCatalogPreservingFavorites(emptyList())

            val snapshot = dataSource.observePagedTracks().asSnapshot()
            assertTrue(snapshot.isEmpty())
        }

    @Test
    fun `favorites and refresh metadata survive database reopen`() = runTest {
        dataSource.replaceCatalogPreservingFavorites(
            listOf(
                track(id = 10L, groupingId = 1L, title = "Ten"),
                track(id = 20L, groupingId = 1L, title = "Twenty")
            )
        )
        dataSource.setFavorite(id = 20L, isFavorite = true)
        dataSource.markRefreshSuccess(1_700_000_000_000L)

        database.close()
        database = openDatabase(dbFile)
        dataSource = createDataSource(database)

        val favoritesSnapshot = dataSource.observePagedFavoriteTracks().asSnapshot()
        assertEquals(listOf(20L), favoritesSnapshot.map { it.id })
        assertTrue(favoritesSnapshot.single().isFavorite)
        assertEquals(1_700_000_000_000L, dataSource.lastSuccessfulRefreshEpochMs())
    }

    @Test
    fun `observeTrack emits matching track and null for missing id`() = runTest {
        dataSource.replaceCatalogPreservingFavorites(
            listOf(track(id = 5L, groupingId = 1L, title = "Five"))
        )

        dataSource.observeTrack(5L).test {
            assertEquals("Five", awaitItem()?.title)
            cancelAndIgnoreRemainingEvents()
        }

        dataSource.observeTrack(999L).test {
            assertNull(awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    private fun openDatabase(file: File): AlbumsDatabase {
        val testContext = object : ContextWrapper(null) {
            override fun getApplicationContext() = this
            override fun getDatabasePath(name: String) = File(name)
        }
        return Room.databaseBuilder<AlbumsDatabase>(
            context = testContext,
            name = file.absolutePath
        )
            .setDriver(BundledSQLiteDriver())
            .build()
    }

    private fun createDataSource(db: AlbumsDatabase): TrackLocalDataSourceImpl {
        return TrackLocalDataSourceImpl(
            trackDao = db.trackDao(),
            catalogMetadataDao = db.catalogMetadataDao(),
            mapper = TrackLocalMapper()
        )
    }

    private fun track(id: Long, groupingId: Long, title: String) = Track(
        id = id,
        albumId = groupingId,
        title = title,
        imageUrl = "https://example.com/$id.png",
        thumbnailUrl = "https://example.com/thumb/$id.png",
        isFavorite = false
    )
}
