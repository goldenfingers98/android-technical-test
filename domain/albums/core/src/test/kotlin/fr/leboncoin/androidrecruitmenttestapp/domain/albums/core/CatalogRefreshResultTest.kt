package fr.leboncoin.androidrecruitmenttestapp.domain.albums.core

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertSame

class CatalogRefreshResultTest {
    @Test
    fun successAllowsEmptyAndNonEmptyCatalogs() {
        assertEquals(CatalogRefreshResult.Success(0), CatalogRefreshResult.Success(albumCount = 0))
        assertEquals(CatalogRefreshResult.Success(3), CatalogRefreshResult.Success(albumCount = 3))
    }

    @Test
    fun successRejectsNegativeAlbumCount() {
        assertFailsWith<IllegalArgumentException> { CatalogRefreshResult.Success(albumCount = -1) }
    }

    @Test
    fun failurePreservesItsCause() {
        val cause = IllegalStateException("offline")

        val result = CatalogRefreshResult.Failure(cause)

        assertSame(cause, result.cause)
    }
}