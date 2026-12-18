package fr.leboncoin.androidrecruitmenttestapp.application.albums

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.model.Track
import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.api.TrackServicePort
import fr.leboncoin.androidrecruitmenttestapp.domain.common.state.ResourceState
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.api.TrackingServicePort
import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Factory

@Factory
class ObserveTrackUseCase(
    private val service: TrackServicePort,
    private val trackingService: TrackingServicePort
) {
    operator fun invoke(trackId: Long): Flow<ResourceState<Track>> {
        if (trackId > 0L) {
            trackingService.track(AnalyticsEvent.TrackSelected(trackId))
        }
        return service.observeTrack(trackId)
    }
}
