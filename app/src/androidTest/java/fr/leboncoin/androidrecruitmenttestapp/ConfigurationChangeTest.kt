/*
 * Copyright (c) 2026 leboncoin. All rights reserved.
 * Unauthorized copying of this file, via any medium, is strictly prohibited.
 * Proprietary and confidential.
 */
package fr.leboncoin.androidrecruitmenttestapp

import android.content.res.Configuration
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.util.Locale
import fr.leboncoin.androidrecruitmenttestapp.ui.albums.R as AlbumsUiR

@RunWith(AndroidJUnit4::class)
class ConfigurationChangeTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun activityRecreationRetainsFilterControls() {
        val allLabel = composeRule.activity.getString(AlbumsUiR.string.tracks_filter_all)
        composeRule.onNodeWithText(allLabel).assertIsDisplayed()

        composeRule.activityRule.scenario.recreate()
        composeRule.waitForIdle()

        composeRule.onNodeWithText(allLabel).assertIsDisplayed()
    }

    @Test
    fun darkModeConfigurationDoesNotCrash() {
        composeRule.activityRule.scenario.onActivity { activity ->
            val nightConfig = Configuration(activity.resources.configuration).apply {
                uiMode = (uiMode and Configuration.UI_MODE_NIGHT_MASK.inv()) or
                    Configuration.UI_MODE_NIGHT_YES
            }
            val localizedContext = activity.createConfigurationContext(nightConfig)
            assertEquals(
                Configuration.UI_MODE_NIGHT_YES,
                localizedContext.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
            )
        }
    }

    @Test
    fun englishAndFrenchLocalesResolveResourceStrings() {
        composeRule.activityRule.scenario.onActivity { activity ->
            val enConfig = Configuration(activity.resources.configuration).apply {
                setLocale(Locale.ENGLISH)
            }
            val frConfig = Configuration(activity.resources.configuration).apply {
                setLocale(Locale.FRENCH)
            }

            val enAll = activity.createConfigurationContext(enConfig)
                .getString(AlbumsUiR.string.tracks_filter_all)
            val frAll = activity.createConfigurationContext(frConfig)
                .getString(AlbumsUiR.string.tracks_filter_all)

            assertEquals("All", enAll)
            assertEquals("Tous", frAll)
        }
    }
}
