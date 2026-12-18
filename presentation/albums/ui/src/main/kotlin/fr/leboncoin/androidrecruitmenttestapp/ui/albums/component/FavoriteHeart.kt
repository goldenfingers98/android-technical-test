/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.ui.albums.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.adevinta.spark.ExperimentalSparkApi
import com.adevinta.spark.components.icons.Icon
import com.adevinta.spark.components.icons.IconButton
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.R
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.theme.AlbumsTheme

/**
 * Displays the current favorite state as an accessible toggle button.
 * @param isFavorite Whether the item is currently favorite.
 * @param onToggle Called when the user requests the opposite favorite state.
 */
@OptIn(ExperimentalSparkApi::class)
@Composable
fun FavoriteHeart(
    modifier: Modifier = Modifier,
    isFavorite: Boolean,
    onToggle: () -> Unit
) {
    val description = if (isFavorite) {
        stringResource(R.string.tracks_favorite_remove)
    } else {
        stringResource(R.string.tracks_favorite_add)
    }

    IconButton(
        modifier = modifier,
        onClick = onToggle
    ) {
        Icon(
            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
            contentDescription = description,
            tint = if (isFavorite) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun FavoriteHeartSelectedPreview() {
    AlbumsTheme {
        FavoriteHeart(isFavorite = true, onToggle = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun FavoriteHeartUnselectedPreview() {
    AlbumsTheme {
        FavoriteHeart(isFavorite = false, onToggle = {})
    }
}
