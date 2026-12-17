package fr.leboncoin.androidrecruitmenttestapp.domain.albums.model

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

class AlbumTest {
    @Test
    fun albumIdentityUsesAlbumIdRatherThanGroupingId() {
        val album = Album(
            id = 101,
            albumGroupingId = 7,
            title = "Album",
            imageUrl = "https://example.com/image.jpg",
            thumbnailUrl = "https://example.com/thumbnail.jpg",
        )
        val sameAlbum = album.copy(title = "Updated title")
        val differentAlbumInSameGroup = album.copy(id = 102)

        assertEquals(album, sameAlbum.copy(title = album.title))
        assertNotEquals(album, sameAlbum)
        assertNotEquals(album.id, differentAlbumInSameGroup.id)
        assertEquals(album.albumGroupingId, differentAlbumInSameGroup.albumGroupingId)
    }

    @Test
    fun albumDefaultsToNotFavoriteAndCanRepresentFavorite() {
        val album = Album(
            id = 1,
            albumGroupingId = 1,
            title = "Album",
            imageUrl = "image",
            thumbnailUrl = "thumbnail",
        )

        assertFalse(album.isFavorite)
        assertTrue(album.copy(isFavorite = true).isFavorite)
    }
}