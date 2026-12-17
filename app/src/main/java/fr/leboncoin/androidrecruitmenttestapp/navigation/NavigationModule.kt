package fr.leboncoin.androidrecruitmenttestapp.navigation

import fr.leboncoin.androidrecruitmenttestapp.ui.kit.navigation.Navigator
import org.koin.core.annotation.Configuration
import org.koin.core.annotation.Module
import org.koin.core.annotation.Single

@Module
@Configuration
class NavigationModule {
    @Single(binds = [Navigator::class])
    fun provideNavigator(): Navigator = NavigatorImpl()
}
