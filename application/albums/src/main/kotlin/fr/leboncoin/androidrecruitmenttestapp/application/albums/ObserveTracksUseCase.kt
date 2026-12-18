package fr.leboncoin.androidrecruitmenttestapp.application.albums

import androidx.paging.PagingData
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.api.TrackServicePort
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.api.TrackingServicePort
import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Factory

@Factory
class ObserveTracksUseCase(
    private val service: TrackServicePort,
    private val trackingService: TrackingServicePort
) {
    operator fun invoke(filter: TracksFilter = TracksFilter.All): Flow<PagingData<Track>> {
        trackingService.track(AnalyticsEvent.CatalogViewed)
        return service.observeTracks(favoritesOnly = filter == TracksFilter.Favorites)
    }
}
