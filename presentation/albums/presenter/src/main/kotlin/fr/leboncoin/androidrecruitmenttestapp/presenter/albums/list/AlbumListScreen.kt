package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail.AlbumDetailDestination
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListContent
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListEventHandler
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.navigation.Navigator
import kotlinx.serialization.Serializable
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@Serializable
data object AlbumListDestination : NavKey

@Composable
fun AlbumListScreen(
    modifier: Modifier = Modifier,
    viewModel: AlbumListViewModel = koinViewModel(),
    navigator: Navigator = koinInject()
) {
    val uiState by viewModel.uiState.collectAsState()
    val eventHandler = remember(viewModel, navigator) {
        object : AlbumListEventHandler by viewModel {
            override fun onAlbumClick(albumId: Long) {
                viewModel.onAlbumClick(albumId)
                navigator.navigateTo(AlbumDetailDestination(albumId))
            }
        }
    }

    AlbumListContent(
        modifier = modifier,
        uiState = uiState,
        eventHandler = eventHandler
    )
}
