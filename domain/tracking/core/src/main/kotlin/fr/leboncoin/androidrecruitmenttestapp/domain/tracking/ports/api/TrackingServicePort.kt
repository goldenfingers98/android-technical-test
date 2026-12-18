/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.api

import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent

/**
 * Defines the analytics event operation exposed to application use cases.
 */
interface TrackingServicePort {
    /**
     * Forwards a domain analytics event for handling.
     * @param event Event describing the user or catalog action.
     */
    fun track(event: AnalyticsEvent)
}
