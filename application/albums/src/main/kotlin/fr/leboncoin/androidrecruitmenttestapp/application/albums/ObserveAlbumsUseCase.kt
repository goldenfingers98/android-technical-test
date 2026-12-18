package fr.leboncoin.androidrecruitmenttestapp.application.albums

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Album
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.api.AlbumServicePort
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.api.TrackingServicePort
import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Factory

@Factory
class ObserveAlbumsUseCase(
    private val service: AlbumServicePort,
    private val trackingService: TrackingServicePort
) {
    operator fun invoke(filter: AlbumsFilter = AlbumsFilter.All): Flow<PagingData<Album>> {
        trackingService.track(AnalyticsEvent.CatalogViewed)
        return service.observeAlbums(favoritesOnly = filter == AlbumsFilter.Favorites)
    }
}
