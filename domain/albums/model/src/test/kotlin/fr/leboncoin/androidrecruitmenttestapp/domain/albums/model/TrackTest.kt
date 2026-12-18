/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.domain.albums.model

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

class TrackTest {

    @Test
    fun `track identity uses id rather than albumId`() {
        val first = Track(
            id = 1L,
            albumId = 10L,
            title = "First",
            imageUrl = "https://example.com/1.png",
            thumbnailUrl = "https://example.com/thumb/1.png"
        )
        val second = Track(
            id = 2L,
            albumId = 10L,
            title = "Second",
            imageUrl = "https://example.com/2.png",
            thumbnailUrl = "https://example.com/thumb/2.png"
        )

        assertNotEquals(first, second)
        assertEquals(first.albumId, second.albumId)
    }

    @Test
    fun `track defaults to not favorite and can represent favorite`() {
        val track = Track(
            id = 5L,
            albumId = 1L,
            title = "Favorite candidate",
            imageUrl = "https://example.com/5.png",
            thumbnailUrl = "https://example.com/thumb/5.png"
        )

        assertFalse(track.isFavorite)
        assertTrue(track.copy(isFavorite = true).isFavorite)
    }
}
