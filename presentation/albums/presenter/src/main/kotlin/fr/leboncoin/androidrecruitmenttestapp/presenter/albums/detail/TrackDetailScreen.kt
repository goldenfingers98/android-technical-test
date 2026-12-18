/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.TrackDetailContent
import kotlinx.serialization.Serializable
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

/**
 * Navigation key identifying the detail screen for an Album ID.
 * @param trackId Album ID of the item to display.
 */
@Serializable
data class TrackDetailDestination(val trackId: Long) : NavKey

/**
 * Collects detail state from its ViewModel and renders the stateless detail content.
 * @param trackId Album ID used to create or retrieve the detail ViewModel.
 */
@Composable
fun TrackDetailScreen(
    trackId: Long,
    modifier: Modifier = Modifier,
    viewModel: TrackDetailViewModel = koinViewModel(
        key = trackId.toString(),
        parameters = { parametersOf(trackId) }
    )
) {
    val uiState by viewModel.uiState.collectAsState()

    TrackDetailContent(
        modifier = modifier,
        uiState = uiState,
        eventHandler = viewModel
    )
}
