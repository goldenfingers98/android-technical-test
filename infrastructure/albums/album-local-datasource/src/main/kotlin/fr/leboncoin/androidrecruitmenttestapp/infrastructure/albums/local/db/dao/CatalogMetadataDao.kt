package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity.CatalogMetadataEntity

@Dao
interface CatalogMetadataDao {
    @Query("SELECT * FROM catalog_metadata WHERE id = :id")
    suspend fun getMetadata(id: Int = CatalogMetadataEntity.SINGLETON_ID): CatalogMetadataEntity?

    @Upsert
    suspend fun upsert(entity: CatalogMetadataEntity)
}
