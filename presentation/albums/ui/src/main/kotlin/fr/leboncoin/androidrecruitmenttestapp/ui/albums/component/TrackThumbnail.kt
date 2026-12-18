/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.ui.albums.component

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.R
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.theme.AlbumsTheme

/**
 * Contains the artwork URL and accessibility description needed by a thumbnail.
 */
@Immutable
data class TrackThumbnailUi(
    val imageUrl: String,
    val contentDescription: String
)

/**
 * Loads and crops album-item artwork, showing a placeholder when loading fails.
 * @param uiState Artwork URL and accessibility description.
 */
@Composable
fun TrackThumbnail(
    modifier: Modifier = Modifier,
    uiState: TrackThumbnailUi
) {
    val placeholderPainter = painterResource(R.drawable.ic_album_placeholder)
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data(uiState.imageUrl)
            .crossfade(true)
            .build(),
        contentDescription = uiState.contentDescription,
        placeholder = placeholderPainter,
        error = placeholderPainter,
        contentScale = ContentScale.Crop,
        modifier = modifier
            .size(64.dp)
            .clip(RoundedCornerShape(8.dp))
    )
}

@Preview(showBackground = true)
@Composable
private fun TrackThumbnailPreview() {
    AlbumsTheme {
        TrackThumbnail(
            uiState = TrackThumbnailUi(
                imageUrl = "https://via.placeholder.com/150/92c952",
                contentDescription = "Artwork for Track"
            )
        )
    }
}
