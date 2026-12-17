package fr.leboncoin.androidrecruitmenttestapp.di

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.analytics.AlbumAnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.spi.AnalyticsPort
import org.koin.core.annotation.Configuration
import org.koin.core.annotation.KoinApplication
import org.koin.core.annotation.Module
import org.koin.core.annotation.Single

@KoinApplication
class AppModule

@Module
@Configuration
class AppAnalyticsModule {
    @Single(binds = [AnalyticsPort::class])
    fun provideAnalyticsPort(): AnalyticsPort = NoOpAnalyticsAdapter()
}

class NoOpAnalyticsAdapter : AnalyticsPort {
    override fun track(event: AlbumAnalyticsEvent) = Unit
}