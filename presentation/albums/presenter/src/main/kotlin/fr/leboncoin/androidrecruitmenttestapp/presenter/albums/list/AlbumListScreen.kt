package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.list

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListContent
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AlbumListScreen(
    modifier: Modifier = Modifier,
    viewModel: AlbumListViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    AlbumListContent(
        modifier = modifier,
        uiState = uiState,
        eventHandler = viewModel
    )
}
