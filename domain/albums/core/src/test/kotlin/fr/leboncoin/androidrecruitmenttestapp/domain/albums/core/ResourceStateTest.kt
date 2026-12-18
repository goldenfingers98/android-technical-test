/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.domain.albums.core

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import kotlin.test.Test
import kotlin.test.assertEquals

class ResourceStateTest {

    @Test
    fun `track lookup can represent loading, success, error, and not found`() {
        val track = Track(
            id = 1L,
            albumId = 1L,
            title = "Title",
            imageUrl = "https://example.com/1.png",
            thumbnailUrl = "https://example.com/thumb/1.png"
        )
        val states: List<ResourceState<Track>> = listOf(
            ResourceState.Loading,
            ResourceState.Success(track),
            ResourceState.Error(IllegalStateException("offline")),
            ResourceState.NotFound
        )

        assertEquals(ResourceState.Loading, states[0])
        assertEquals(ResourceState.Success(track), states[1])
    }
}
