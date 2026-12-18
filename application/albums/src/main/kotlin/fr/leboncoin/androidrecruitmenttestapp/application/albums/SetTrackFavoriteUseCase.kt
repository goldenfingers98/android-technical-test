package fr.leboncoin.androidrecruitmenttestapp.application.albums

import fr.leboncoin.androidrecruitmenttestapp.domain.albums.ports.api.TrackServicePort
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent
import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.api.TrackingServicePort
import org.koin.core.annotation.Factory

@Factory
class SetTrackFavoriteUseCase(
    private val service: TrackServicePort,
    private val trackingService: TrackingServicePort
) {
    suspend operator fun invoke(albumId: Long, isFavorite: Boolean): Result<Unit> {
        return service.setFavorite(albumId, isFavorite).onSuccess {
            trackingService.track(AnalyticsEvent.FavoriteToggled(albumId, isFavorite))
        }
    }
}
