package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.AlbumDetailContent
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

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
