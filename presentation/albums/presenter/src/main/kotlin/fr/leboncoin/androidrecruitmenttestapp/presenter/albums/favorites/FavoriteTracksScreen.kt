/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.favorites

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListContent
import kotlinx.serialization.Serializable
import org.koin.compose.viewmodel.koinViewModel

/**
 * Navigation key for the favorites list screen.
 */
@Serializable
data object FavoriteTracksDestination : NavKey

/**
 * Collects favorite-list state from its ViewModel and renders the shared list content.
 */
@Composable
fun FavoriteTracksScreen(
    modifier: Modifier = Modifier,
    viewModel: FavoriteTracksViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    TrackListContent(
        modifier = modifier,
        uiState = uiState,
        eventHandler = viewModel
    )
}
