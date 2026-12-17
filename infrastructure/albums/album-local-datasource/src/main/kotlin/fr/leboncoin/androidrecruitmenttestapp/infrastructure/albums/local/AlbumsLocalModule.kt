package fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local

import android.content.Context
import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.AlbumsDatabase
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.dao.AlbumDao
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.db.dao.CatalogMetadataDao
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Configuration
import org.koin.core.annotation.Module
import org.koin.core.annotation.Single

private const val DATABASE_NAME = "albums.db"

@Module
@ComponentScan
@Configuration
class AlbumsLocalModule {

    @Single
    fun provideDatabase(context: Context): AlbumsDatabase {
        return Room.databaseBuilder<AlbumsDatabase>(
            context = context.applicationContext,
            name = DATABASE_NAME
        )
            .setDriver(BundledSQLiteDriver())
            .build()
    }

    @Single
    fun provideAlbumDao(database: AlbumsDatabase): AlbumDao = database.albumDao()

    @Single
    fun provideCatalogMetadataDao(database: AlbumsDatabase): CatalogMetadataDao = database.catalogMetadataDao()
}
