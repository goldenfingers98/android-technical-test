/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.R
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListContent
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListEffect
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListFilter
import kotlinx.serialization.Serializable

/**
 * Navigation key for the catalog list and its initial filter.
 * @param initialFilter Filter selected when the list destination opens.
 */
@Serializable
data class TrackListDestination(
    val initialFilter: TrackListFilter = TrackListFilter.All
) : NavKey

/**
 * Collects list state and one-time effects, then renders the stateless list content.
 */
@Composable
fun TrackListScreen(
    modifier: Modifier = Modifier,
    viewModel: TrackListViewModel
) {
    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val favoriteErrorMessage = stringResource(R.string.tracks_error_favorite)

    // TODO centralize snackbar logic
    LaunchedEffect(viewModel) {
        viewModel.effects.collect { effect ->
            when (effect) {
                TrackListEffect.FavoriteUpdateFailed -> {
                    snackbarHostState.showSnackbar(favoriteErrorMessage)
                }
            }
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        TrackListContent(
            modifier = Modifier.fillMaxSize(),
            uiState = uiState,
            eventHandler = viewModel
        )
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
        )
    }
}
