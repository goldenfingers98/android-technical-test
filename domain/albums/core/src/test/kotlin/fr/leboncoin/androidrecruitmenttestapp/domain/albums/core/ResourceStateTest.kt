package fr.leboncoin.androidrecruitmenttestapp.domain.albums.core

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertSame

class ResourceStateTest {
    @Test
    fun albumLookupCanRepresentLoadingSuccessErrorAndNotFound() {
        val album = Album(
            id = 1,
            albumGroupingId = 2,
            title = "Album",
            imageUrl = "image",
            thumbnailUrl = "thumbnail",
        )
        val cause = IllegalStateException("storage unavailable")
        val states: List<ResourceState<Album>> = listOf(
            ResourceState.Loading,
            ResourceState.Success(album),
            ResourceState.Error(cause),
            ResourceState.NotFound,
        )

        assertEquals(ResourceState.Loading, states[0])
        assertEquals(ResourceState.Success(album), states[1])
        assertSame(cause, (states[2] as ResourceState.Error).error)
        assertEquals(ResourceState.NotFound, states[3])
    }
}