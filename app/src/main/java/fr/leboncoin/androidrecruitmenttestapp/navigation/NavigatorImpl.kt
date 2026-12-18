/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.navigation

import androidx.compose.runtime.Stable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation3.runtime.NavKey
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail.TrackDetailDestination
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list.TrackListDestination
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.navigation.Navigator
import org.koin.core.annotation.Single

/**
 * Maintains the app navigation back stack and applies destination changes.
 */
@Stable
@Single(binds = [Navigator::class])
class NavigatorImpl : Navigator {

    override val backStack: SnapshotStateList<NavKey> = mutableStateListOf(TrackListDestination())

    override val currentDestination: NavKey by derivedStateOf { backStack.last() }

    override fun navigateTo(destination: NavKey) {
        if (destination == currentDestination) return
        if (destination is TrackDetailDestination && currentDestination is TrackDetailDestination) {
            backStack.removeAt(backStack.lastIndex)
        }
        backStack.add(destination)
    }

    override fun goBack() {
        if (backStack.size > 1) {
            backStack.removeAt(backStack.lastIndex)
        }
    }
}
