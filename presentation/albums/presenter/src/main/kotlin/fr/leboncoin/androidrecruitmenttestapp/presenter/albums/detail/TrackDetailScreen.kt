package fr.leboncoin.androidrecruitmenttestapp.presenter.albums.detail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.TrackDetailContent
import kotlinx.serialization.Serializable
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Serializable
data class TrackDetailDestination(val trackId: Long) : NavKey

@Composable
fun TrackDetailScreen(
    trackId: Long,
    modifier: Modifier = Modifier,
    viewModel: TrackDetailViewModel = koinViewModel(
        key = trackId.toString(),
        parameters = { parametersOf(trackId) }
    )
) {
    val uiState by viewModel.uiState.collectAsState()

    TrackDetailContent(
        modifier = modifier,
        uiState = uiState,
        eventHandler = viewModel
    )
}
