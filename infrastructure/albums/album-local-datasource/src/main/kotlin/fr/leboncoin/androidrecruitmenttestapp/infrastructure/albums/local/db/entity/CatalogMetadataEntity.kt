package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "catalog_metadata")
data class CatalogMetadataEntity(
    @PrimaryKey val id: Int = SINGLETON_ID,
    val lastSuccessfulRefreshEpochMs: Long?
) {
    companion object {
        const val SINGLETON_ID = 1
    }
}
