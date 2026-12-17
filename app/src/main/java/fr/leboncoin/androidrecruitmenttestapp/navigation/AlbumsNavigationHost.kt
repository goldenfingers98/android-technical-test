package fr.leboncoin.androidrecruitmenttestapp.navigation

import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail.AlbumDetailDestination
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail.AlbumDetailScreen
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list.AlbumListDestination
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list.AlbumListScreen
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.navigation.Navigator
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
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<AlbumListDestination>(
                metadata = ListDetailSceneStrategy.listPane()
            ) {
                AlbumListScreen()
            }

            entry<AlbumDetailDestination>(
                metadata = ListDetailSceneStrategy.detailPane()
            ) { key ->
                AlbumDetailScreen(albumId = key.albumId)
            }
        }
    )
}
