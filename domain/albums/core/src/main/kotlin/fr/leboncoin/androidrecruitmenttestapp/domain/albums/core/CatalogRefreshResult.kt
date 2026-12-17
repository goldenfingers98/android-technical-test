package fr.leboncoin.androidrecruitmenttestapp.domain.albums.core

sealed interface CatalogRefreshResult {
    data class Success(val albumCount: Int) : CatalogRefreshResult {
        init {
            require(albumCount >= 0) { "Album count cannot be negative" }
        }
    }

    data class Failure(val cause: Throwable) : CatalogRefreshResult
}