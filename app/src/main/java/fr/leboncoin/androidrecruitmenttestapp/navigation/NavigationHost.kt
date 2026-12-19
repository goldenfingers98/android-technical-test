/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail.TrackDetailDestination
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail.TrackDetailScreen
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.favorites.FavoriteTracksDestination
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.favorites.FavoriteTracksScreen
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list.TrackListDestination
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list.TrackListScreen
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.navigation.Navigator
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.state.EmptyContent
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.R as AlbumsUiR

/**
 * Builds typed Navigation 3 destinations and the adaptive list-detail scene for track browsing.
 */
@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun NavigationHost(
    modifier: Modifier = Modifier,
    navigator: Navigator = koinInject()
) {
    val listDetailStrategy = rememberListDetailSceneStrategy<NavKey>()

    NavDisplay(
        modifier = modifier,
        backStack = navigator.backStack,
        onBack = navigator::goBack,
        sceneStrategies = listOf(listDetailStrategy),
        popTransitionSpec = {
            fadeIn() togetherWith fadeOut()
        },
        predictivePopTransitionSpec = {
            fadeIn() togetherWith fadeOut()
        },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<TrackListDestination>(
                metadata = ListDetailSceneStrategy.listPane(
                    detailPlaceholder = {
                        EmptyContent(
                            message = stringResource(AlbumsUiR.string.tracks_detail_placeholder)
                        )
                    }
                )
            ) { key ->
                TrackListScreen(viewModel = koinViewModel { parametersOf(key.initialFilter) })
            }

            entry<FavoriteTracksDestination>(
                metadata = ListDetailSceneStrategy.listPane(
                    detailPlaceholder = {
                        EmptyContent(
                            message = stringResource(AlbumsUiR.string.tracks_detail_placeholder)
                        )
                    }
                )
            ) {
                FavoriteTracksScreen()
            }

            entry<TrackDetailDestination>(
                metadata = ListDetailSceneStrategy.detailPane()
            ) { key ->
                TrackDetailScreen(trackId = key.trackId)
            }
        }
    )
}
