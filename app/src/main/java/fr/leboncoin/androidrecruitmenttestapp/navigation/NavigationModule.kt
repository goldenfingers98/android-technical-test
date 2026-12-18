/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp.navigation

import fr.leboncoin.androidrecruitmenttestapp.ui.kit.navigation.Navigator
import org.koin.core.annotation.Configuration
import org.koin.core.annotation.Module
import org.koin.core.annotation.Single

/**
 * Registers the app navigation implementation with Koin.
 */
@Module
@Configuration
class NavigationModule {
    /**
     * Creates the navigator that owns the app destination back stack.
     */
    @Single(binds = [Navigator::class])
    fun provideNavigator(): Navigator = NavigatorImpl()
}
