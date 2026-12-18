/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Stores the timestamp of the last successful catalog refresh in Room.
 */
@Entity(tableName = "catalog_metadata")
data class CatalogMetadataEntity(
    @PrimaryKey val id: Int = SINGLETON_ID,
    val lastSuccessfulRefreshEpochMs: Long?
) {
    companion object {
        const val SINGLETON_ID = 1
    }
}
