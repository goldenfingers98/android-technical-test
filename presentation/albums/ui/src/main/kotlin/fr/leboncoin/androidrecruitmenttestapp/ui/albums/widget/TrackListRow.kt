package fr.leboncoin.androidrecruitmenttestapp.ui.albums.widget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.adevinta.spark.SparkTheme
import com.adevinta.spark.components.card.Card
import com.adevinta.spark.components.card.CardDefaults
import com.adevinta.spark.components.text.Text
import com.adevinta.spark.tokens.contentColorFor
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.R
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.component.AlbumChip
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.component.FavoriteHeart
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.component.TrackIdChip
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.component.TrackThumbnail
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.component.TrackThumbnailUi
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.view.list.TrackListItemUi
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.theme.AlbumsTheme

@Stable
interface TrackListRowEventHandler {
    fun onClick()
    fun onToggleFavorite()
}

@Composable
fun TrackListRow(
    modifier: Modifier = Modifier,
    uiState: TrackListItemUi,
    eventHandler: TrackListRowEventHandler
) {
    Card.Flat(
        modifier = modifier
            .fillMaxWidth()
            .height(120.dp)
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(0.dp),
        colors = SparkTheme.colors.neutralContainer,
        onClick = eventHandler::onClick
    ) {
        Row {
            TrackThumbnail(
                modifier = Modifier
                    .fillMaxHeight()
                    .aspectRatio(1f),
                uiState = TrackThumbnailUi(
                    imageUrl = uiState.thumbnailUrl,
                    contentDescription = stringResource(
                        R.string.tracks_artwork_description,
                        uiState.title
                    )
                )
            )
            TrackRowBody(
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
private fun TrackRowBody(
    modifier: Modifier = Modifier,
    uiState: TrackListItemUi,
    onToggleFavorite: () -> Unit
) {
    Column(modifier = modifier) {
        Text(
            text = uiState.title,
            style = SparkTheme.typography.headline2,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.weight(1f))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TrackChips(
                modifier = Modifier.weight(1f),
                uiState = uiState
            )
            FavoriteHeart(
                isFavorite = uiState.isFavorite,
                onToggle = onToggleFavorite
            )
        }
    }
}

@Composable
private fun TrackChips(
    modifier: Modifier = Modifier,
    uiState: TrackListItemUi
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        AlbumChip(
            modifier = Modifier.weight(1f, fill = false),
            albumId = uiState.albumId
        )
        TrackIdChip(
            modifier = Modifier.weight(1f, fill = false),
            trackId = uiState.idLabel
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun TrackListRowPreview() {
    AlbumsTheme {
        TrackListRow(
            uiState = TrackListItemUi(
                id = 1L,
                idLabel = "1",
                albumId = "2",
                title = "Accusamus beatae ad facilis cum similique qui sunt",
                thumbnailUrl = "https://via.placeholder.com/150/92c952",
                isFavorite = true
            ),
            eventHandler = object : TrackListRowEventHandler {
                override fun onClick() = Unit
                override fun onToggleFavorite() = Unit
            }
        )
    }
}
