/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.ui.kit.navigation

import androidx.compose.runtime.Stable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation3.runtime.NavKey

/**
 * Exposes the Navigation 3 back stack and destination navigation actions to presentation code.
 */
@Stable
interface Navigator {
    val backStack: SnapshotStateList<NavKey>
    val currentDestination: NavKey

    /**
     * Pushes a destination onto the navigation back stack.
     * @param destination Typed destination to open.
     */
    fun navigateTo(destination: NavKey)

    /**
     * Removes the current destination when the back stack permits it.
     */
    fun goBack()
}
