/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.favorites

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
    // TODO centralize snackbar
    val snackbarHostState = remember { SnackbarHostState() }
    val favoriteErrorMessage = stringResource(R.string.tracks_error_favorite)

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
