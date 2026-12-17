package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.dao.AlbumDao
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.dao.CatalogMetadataDao
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity.AlbumEntity
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.entity.CatalogMetadataEntity

@Database(
    entities = [
        AlbumEntity::class,
        CatalogMetadataEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AlbumsDatabase : RoomDatabase() {
    abstract fun albumDao(): AlbumDao
    abstract fun catalogMetadataDao(): CatalogMetadataDao
}
