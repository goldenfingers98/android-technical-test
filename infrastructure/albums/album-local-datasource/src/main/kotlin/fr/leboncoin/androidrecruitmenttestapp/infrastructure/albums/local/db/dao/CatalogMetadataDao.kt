/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity.CatalogMetadataEntity

/**
 * Reads and writes the persisted catalog metadata.
 */
@Dao
interface CatalogMetadataDao {
    /**
     * Returns the refresh metadata row for an ID, defaulting to the singleton row.
     * @param id Metadata row identifier.
     */
    @Query("SELECT * FROM catalog_metadata WHERE id = :id")
    suspend fun getMetadata(id: Int = CatalogMetadataEntity.SINGLETON_ID): CatalogMetadataEntity?

    /**
     * Inserts or replaces the catalog refresh metadata row.
     * @param entity Metadata to persist.
     */
    @Upsert
    suspend fun upsert(entity: CatalogMetadataEntity)
}
