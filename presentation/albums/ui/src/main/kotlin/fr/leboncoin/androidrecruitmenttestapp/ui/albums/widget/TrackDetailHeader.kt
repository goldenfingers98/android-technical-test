/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.ui.albums.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.adevinta.spark.components.text.Text
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.R
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.component.FavoriteHeart
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.TrackDetailUi
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.theme.AlbumsTheme

/**
 * Shows full-size artwork and identifying details with a favorite action.
 * @param uiState Display-ready item details.
 * @param onToggleFavorite Called when the favorite control is activated.
 */
@Composable
fun TrackDetailHeader(
    modifier: Modifier = Modifier,
    uiState: TrackDetailUi,
    onToggleFavorite: () -> Unit
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        val placeholderPainter = painterResource(R.drawable.ic_album_placeholder)
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(uiState.imageUrl)
                .crossfade(true)
                .build(),
            contentDescription = stringResource(R.string.tracks_artwork_description, uiState.title),
            placeholder = placeholderPainter,
            error = placeholderPainter,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(12.dp))
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = uiState.title,
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = stringResource(R.string.track_album_id, uiState.albumId),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = stringResource(R.string.track_id, uiState.id),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            FavoriteHeart(
                isFavorite = uiState.isFavorite,
                onToggle = onToggleFavorite
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TrackDetailHeaderPreview() {
    AlbumsTheme {
        TrackDetailHeader(
            uiState = TrackDetailUi(
                id = "10",
                albumId = "2",
                title = "Accusamus beatae ad facilis cum similique qui sunt",
                imageUrl = "https://via.placeholder.com/600/92c952",
                isFavorite = false
            ),
            onToggleFavorite = {}
        )
    }
}
