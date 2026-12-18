package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.dao.TrackDao
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.dao.CatalogMetadataDao
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity.TrackEntity
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity.CatalogMetadataEntity

@Database(
    entities = [
        TrackEntity::class,
        CatalogMetadataEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AlbumsDatabase : RoomDatabase() {
    abstract fun trackDao(): TrackDao
    abstract fun catalogMetadataDao(): CatalogMetadataDao
}
