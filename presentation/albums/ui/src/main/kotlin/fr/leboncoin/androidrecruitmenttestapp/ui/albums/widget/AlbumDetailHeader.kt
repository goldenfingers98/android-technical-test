package fr.leboncoin.androidrecruitmenttestapp.ui.albums.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.R
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.component.FavoriteHeart
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.detail.AlbumDetailUi
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.theme.AlbumsTheme

@Composable
fun AlbumDetailHeader(
    modifier: Modifier = Modifier,
    uiState: AlbumDetailUi,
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
            contentDescription = stringResource(R.string.albums_artwork_description, uiState.title),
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
                    text = stringResource(R.string.albums_grouping_id, uiState.albumGroupingId),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = stringResource(R.string.albums_item_id, uiState.id),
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
private fun AlbumDetailHeaderPreview() {
    AlbumsTheme {
        AlbumDetailHeader(
            uiState = AlbumDetailUi(
                id = 10L,
                albumGroupingId = 2L,
                title = "Accusamus beatae ad facilis cum similique qui sunt",
                imageUrl = "https://via.placeholder.com/600/92c952",
                isFavorite = false
            ),
            onToggleFavorite = {}
        )
    }
}
