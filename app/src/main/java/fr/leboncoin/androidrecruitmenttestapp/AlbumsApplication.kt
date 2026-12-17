package fr.leboncoin.androidrecruitmenttestapp

import android.app.Application
import fr.leboncoin.androidrecruitmenttestapp.di.AppModule
import org.koin.android.ext.koin.androidContext
import org.koin.plugin.module.dsl.startKoin

class AlbumsApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin<AppModule> {
            androidContext(this@AlbumsApplication)
        }
    }
}