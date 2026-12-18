/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.domain.tracking.ports.spi

import fr.leboncoin.androidrecruitmenttestapp.domain.tracking.model.AnalyticsEvent

/**
 * Defines the infrastructure boundary for delivering analytics events.
 */
interface TrackingPort {
    /**
     * Delivers one analytics event to the configured tracking adapter.
     * @param event Event describing the user or catalog action.
     */
    fun track(event: AnalyticsEvent)
}
