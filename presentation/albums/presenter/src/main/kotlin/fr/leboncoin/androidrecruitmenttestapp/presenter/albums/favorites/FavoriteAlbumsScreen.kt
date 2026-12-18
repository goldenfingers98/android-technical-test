package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.favorites

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListContent
import kotlinx.serialization.Serializable
import org.koin.compose.viewmodel.koinViewModel

@Serializable
data object FavoriteAlbumsDestination : NavKey

@Composable
fun FavoriteAlbumsScreen(
    modifier: Modifier = Modifier,
    viewModel: FavoriteAlbumsViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    AlbumListContent(
        modifier = modifier,
        uiState = uiState,
        eventHandler = viewModel
    )
}
