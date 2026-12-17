package fr.leboncoin.androidrecruitmenttestapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import fr.leboncoin.androidrecruitmenttestapp.navigation.AlbumsNavigationHost
import fr.leboncoin.androidrecruitmenttestapp.ui.kit.theme.AlbumsTheme
import org.koin.compose.KoinApplication
import org.koin.plugin.module.dsl.koinConfiguration

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KoinApplication(configuration = koinConfiguration<AlbumsApp>()) {
                AlbumsTheme {
                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        AlbumsNavigationHost(
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}
