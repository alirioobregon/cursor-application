package com.example.myapplicationcursor

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplicationcursor.di.appModules
import com.example.myapplicationcursor.navigation.AppNavigation
import org.koin.compose.KoinApplication

@Composable
@Preview
fun App() {
    KoinApplication(application = {
        modules(appModules)
    }) {
        MaterialTheme {
            AppNavigation()
        }
    }
}
