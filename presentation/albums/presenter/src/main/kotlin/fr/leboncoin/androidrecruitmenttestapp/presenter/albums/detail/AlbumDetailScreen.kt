package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.AlbumDetailContent
import kotlinx.serialization.Serializable
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Serializable
data class AlbumDetailDestination(val albumId: Long) : NavKey

@Composable
fun AlbumDetailScreen(
    albumId: Long,
    modifier: Modifier = Modifier,
    viewModel: AlbumDetailViewModel = koinViewModel(
        key = albumId.toString(),
        parameters = { parametersOf(albumId) }
    )
) {
    val uiState by viewModel.uiState.collectAsState()

    AlbumDetailContent(
        modifier = modifier,
        uiState = uiState,
        eventHandler = viewModel
    )
}
