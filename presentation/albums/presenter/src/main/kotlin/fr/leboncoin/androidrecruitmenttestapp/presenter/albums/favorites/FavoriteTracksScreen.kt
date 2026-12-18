package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.favorites

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListContent
import kotlinx.serialization.Serializable
import org.koin.compose.viewmodel.koinViewModel

@Serializable
data object FavoriteTracksDestination : NavKey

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
