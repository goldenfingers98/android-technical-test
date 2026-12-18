/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.dao.CatalogMetadataDao
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.dao.TrackDao
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity.CatalogMetadataEntity
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity.TrackEntity

/**
 * Room database containing catalog items and successful-refresh metadata.
 */
@Database(
    entities = [
        TrackEntity::class,
        CatalogMetadataEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AlbumsDatabase : RoomDatabase() {
    /**
     * Returns the DAO for catalog item queries and updates.
     */
    abstract fun trackDao(): TrackDao

    /**
     * Returns the DAO for catalog refresh metadata.
     */
    abstract fun catalogMetadataDao(): CatalogMetadataDao
}
