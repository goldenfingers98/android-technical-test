/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.ui.albums.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.R
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.components.CustomChip
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.theme.AlbumsTheme

/**
 * Displays an album item’s Album ID in a compact chip.
 * @param trackId Display-formatted Album ID.
 */
@Composable
fun TrackIdChip(
    modifier: Modifier = Modifier,
    trackId: String
) {
    CustomChip(
        modifier = modifier,
        text = stringResource(R.string.track_id, trackId)
    )
}

@Preview(showBackground = true)
@Composable
private fun TrackIdChipPreview() {
    AlbumsTheme {
        TrackIdChip(trackId = "1")
    }
}
