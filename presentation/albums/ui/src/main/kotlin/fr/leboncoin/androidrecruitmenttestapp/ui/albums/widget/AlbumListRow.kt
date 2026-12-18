package fr.leboncoin.androidrecruitmenttestapp.ui.albums.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.R
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.component.AlbumGroupingChip
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.component.AlbumIdChip
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.component.AlbumThumbnail
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.component.AlbumThumbnailUi
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.component.FavoriteHeart
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.AlbumListItemUi
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.theme.AlbumsTheme

@Stable
interface AlbumListRowEventHandler {
    fun onClick()
    fun onToggleFavorite()
}

@Composable
fun AlbumListRow(
    modifier: Modifier = Modifier,
    uiState: AlbumListItemUi,
    eventHandler: AlbumListRowEventHandler
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(120.dp)
            .padding(horizontal = 16.dp),
        onClick = eventHandler::onClick
    ) {
        Row {
            AlbumThumbnail(
                modifier = Modifier
                    .fillMaxHeight()
                    .aspectRatio(1f),
                uiState = AlbumThumbnailUi(
                    imageUrl = uiState.thumbnailUrl,
                    contentDescription = stringResource(R.string.albums_artwork_description, uiState.title)
                )
            )
            AlbumRowBody(
                modifier = Modifier
                    .weight(1f)
                    .padding(14.dp),
                uiState = uiState,
                onToggleFavorite = eventHandler::onToggleFavorite
            )
        }
    }
}

@Composable
private fun AlbumRowBody(
    modifier: Modifier = Modifier,
    uiState: AlbumListItemUi,
    onToggleFavorite: () -> Unit
) {
    Column(modifier = modifier) {
        Text(
            text = uiState.title,
            style = MaterialTheme.typography.titleSmall,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.weight(1f))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AlbumGroupingChip(albumGroupingId = uiState.albumGroupingId)
            AlbumIdChip(albumId = uiState.id)
            Spacer(modifier = Modifier.weight(1f))
            FavoriteHeart(
                isFavorite = uiState.isFavorite,
                onToggle = onToggleFavorite
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AlbumListRowPreview() {
    AlbumsTheme {
        AlbumListRow(
            uiState = AlbumListItemUi(
                id = 1L,
                albumGroupingId = 2L,
                title = "Accusamus beatae ad facilis cum similique qui sunt",
                thumbnailUrl = "https://via.placeholder.com/150/92c952",
                isFavorite = true
            ),
            eventHandler = object : AlbumListRowEventHandler {
                override fun onClick() = Unit
                override fun onToggleFavorite() = Unit
            }
        )
    }
}
