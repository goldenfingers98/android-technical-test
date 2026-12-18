/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.domain.common.state

/**
 * Represents the observable loading, success, failure, or missing state of a resource.
 */
sealed interface ResourceState<out T> {
    /**
     * Indicates that the requested resource is still being loaded.
     */
    data object Loading : ResourceState<Nothing>

    /**
     * Carries the successfully loaded resource value.
     * @param data Loaded value.
     */
    data class Success<T>(val data: T) : ResourceState<T>

    /**
     * Carries the failure encountered while loading a resource.
     * @param error Cause of the failed load.
     */
    data class Error(val error: Throwable) : ResourceState<Nothing>

    /**
     * Indicates that the requested resource does not exist.
     */
    data object NotFound : ResourceState<Nothing>
}