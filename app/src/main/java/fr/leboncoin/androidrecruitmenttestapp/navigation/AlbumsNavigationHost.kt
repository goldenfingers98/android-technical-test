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
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail.AlbumDetailDestination
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail.AlbumDetailScreen
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.favorites.FavoriteAlbumsDestination
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.favorites.FavoriteAlbumsScreen
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list.AlbumListDestination
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list.AlbumListScreen
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.R as AlbumsUiR
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.navigation.Navigator
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.state.EmptyContent
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun AlbumsNavigationHost(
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
            entry<AlbumListDestination>(
                metadata = ListDetailSceneStrategy.listPane(
                    detailPlaceholder = {
                        EmptyContent(
                            message = stringResource(AlbumsUiR.string.albums_detail_placeholder)
                        )
                    }
                )
            ) {
                AlbumListScreen()
            }

            entry<FavoriteAlbumsDestination>(
                metadata = ListDetailSceneStrategy.listPane(
                    detailPlaceholder = {
                        EmptyContent(
                            message = stringResource(AlbumsUiR.string.albums_detail_placeholder)
                        )
                    }
                )
            ) {
                FavoriteAlbumsScreen()
            }

            entry<AlbumDetailDestination>(
                metadata = ListDetailSceneStrategy.detailPane()
            ) { key ->
                AlbumDetailScreen(albumId = key.albumId)
            }
        }
    )
}
