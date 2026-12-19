/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.mapper

import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.remote.model.TrackResponseDto
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse

class TrackRemoteMapperTest {

    private val mapper = TrackRemoteMapper()

    @Test
    fun `map returns domain Track for valid DTO`() {
        val dto = TrackResponseDto(
            id = 1L,
            albumId = 2L,
            title = "accusamus beatae ad facilis cum similique qui sunt",
            url = "https://via.placeholder.com/600/92c952",
            thumbnailUrl = "https://via.placeholder.com/150/92c952"
        )

        val track = mapper.map(dto)

        assertEquals(1L, track.id)
        assertEquals(2L, track.albumId)
        assertEquals("accusamus beatae ad facilis cum similique qui sunt", track.title)
        assertEquals("https://via.placeholder.com/600/92c952", track.imageUrl)
        assertEquals("https://via.placeholder.com/150/92c952", track.thumbnailUrl)
        assertFalse(track.isFavorite)
    }

    @Test
    fun `map fails when id is not positive`() {
        val dto = TrackResponseDto(
            id = 0L,
            albumId = 1L,
            title = "Title",
            url = "https://example.com/1.png",
            thumbnailUrl = "https://example.com/thumb/1.png"
        )

        assertFailsWith<IllegalArgumentException> {
            mapper.map(dto)
        }
    }

    @Test
    fun `map fails when albumId is not positive`() {
        val dto = TrackResponseDto(
            id = 1L,
            albumId = -1L,
            title = "Title",
            url = "https://example.com/1.png",
            thumbnailUrl = "https://example.com/thumb/1.png"
        )

        assertFailsWith<IllegalArgumentException> {
            mapper.map(dto)
        }
    }

    @Test
    fun `map fails when title is blank`() {
        val dto = TrackResponseDto(
            id = 1L,
            albumId = 1L,
            title = "   ",
            url = "https://example.com/1.png",
            thumbnailUrl = "https://example.com/thumb/1.png"
        )

        assertFailsWith<IllegalArgumentException> {
            mapper.map(dto)
        }
    }

    @Test
    fun `map fails when url is blank`() {
        val dto = TrackResponseDto(
            id = 1L,
            albumId = 1L,
            title = "Title",
            url = "",
            thumbnailUrl = "https://example.com/thumb/1.png"
        )

        assertFailsWith<IllegalArgumentException> {
            mapper.map(dto)
        }
    }

    @Test
    fun `map fails when thumbnailUrl is blank`() {
        val dto = TrackResponseDto(
            id = 1L,
            albumId = 1L,
            title = "Title",
            url = "https://example.com/1.png",
            thumbnailUrl = " "
        )

        assertFailsWith<IllegalArgumentException> {
            mapper.map(dto)
        }
    }
}
