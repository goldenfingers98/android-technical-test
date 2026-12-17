package fr.leboncoin.androidrecruitmenttestapp.di

import fr.leboncoin.androidrecruitmenttestapp.application.albums.AlbumsUseCaseModule
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.core.AlbumsDomainModule
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.data.AlbumsDataModule
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.local.AlbumsLocalModule
import fr.leboncoin.androidrecruitmenttestapp.infrastructure.albums.network.AlbumsNetworkModule
import fr.leboncoin.androidrecruitmenttestapp.presenter.albums.AlbumsPresenterModule
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.KoinApplication
import org.koin.core.annotation.Module

@Module
@ComponentScan
@KoinApplication
class AppModule