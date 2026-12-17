package fr.leboncoin.androidrecruitmenttestapp.domain.albums.core

sealed interface ResourceState<out T> {
    data object Loading : ResourceState<Nothing>

    data class Success<T>(val data: T) : ResourceState<T>

    data class Error(val error: Throwable) : ResourceState<Nothing>

    data object NotFound : ResourceState<Nothing>
}