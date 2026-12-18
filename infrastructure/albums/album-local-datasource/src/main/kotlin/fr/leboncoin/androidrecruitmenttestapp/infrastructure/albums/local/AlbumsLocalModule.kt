/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local

import android.content.Context
import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.AlbumsDatabase
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.dao.CatalogMetadataDao
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.dao.TrackDao
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Configuration
import org.koin.core.annotation.Module
import org.koin.core.annotation.Single

private const val DATABASE_NAME = "albums.db"

/**
 * Provides the Room database and its DAOs to local album data adapters.
 */
@Module
@ComponentScan
@Configuration
class AlbumsLocalModule {

    /**
     * Builds the application-scoped Room database using the bundled SQLite driver.
     */
    @Single
    fun provideDatabase(context: Context): AlbumsDatabase {
        return Room.databaseBuilder<AlbumsDatabase>(
            context = context.applicationContext,
            name = DATABASE_NAME
        )
            .setDriver(BundledSQLiteDriver())
            .build()
    }

    /**
     * Returns the DAO used to query and update catalog items.
     */
    @Single
    fun provideTrackDao(database: AlbumsDatabase): TrackDao = database.trackDao()

    /**
     * Returns the DAO used to persist catalog refresh metadata.
     */
    @Single
    fun provideCatalogMetadataDao(database: AlbumsDatabase): CatalogMetadataDao = database.catalogMetadataDao()
}
