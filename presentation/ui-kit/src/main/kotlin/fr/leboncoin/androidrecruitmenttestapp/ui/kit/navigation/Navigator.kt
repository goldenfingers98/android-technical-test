package fr.leboncoin.androidrecruitmenttestapp.ui.kit.navigation

import androidx.compose.runtime.Stable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation3.runtime.NavKey

@Stable
interface Navigator {
    val backStack: SnapshotStateList<NavKey>
    val currentDestination: NavKey

    fun navigateTo(destination: NavKey)
    fun goBack()
}
