/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.ui.kit.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.adevinta.spark.SparkTheme
import com.adevinta.spark.components.surface.Surface
import com.adevinta.spark.components.text.Text
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.theme.AlbumsTheme

/**
 * Displays short supporting text in the app’s shared chip style.
 * @param text Text shown inside the chip.
 */
@Composable
fun CustomChip(
    modifier: Modifier = Modifier,
    text: String
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.small,
        color = SparkTheme.colors.onNeutralContainer
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = SparkTheme.colors.neutralContainer,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CustomChipPreview() {
    AlbumsTheme {
        CustomChip(text = "Lorem ipsum")
    }
}