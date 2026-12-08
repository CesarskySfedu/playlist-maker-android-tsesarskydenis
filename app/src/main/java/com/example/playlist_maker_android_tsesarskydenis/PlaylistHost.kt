
package com.example.playlist_maker_android_tsesarskydenis

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition

@Composable
fun PlaylistHost() {
    val navController = rememberNavController()

    val currentBackStackEntry by navController.currentBackStackEntryAsState()

    val currentRoute = currentBackStackEntry?.destination?.route

    val backgroundColor = if (currentRoute == Screen.MAIN.name) {
        Color(0xFF3772E7)
    } else {
        Color.White
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = backgroundColor
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.MAIN.name,
            modifier = Modifier.padding(innerPadding),
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None },
            popEnterTransition = { EnterTransition.None },
            popExitTransition = { ExitTransition.None }
        ) {
            composable(Screen.MAIN.name) {
                MainScreen(
                    onSearchClick = {
                        navController.navigate(Screen.SEARCH.name)
                    },
                    onSettingsClick = {
                        navController.navigate(Screen.SETTINGS.name)
                    }
                )
            }

            composable(Screen.SEARCH.name) {
                SearchScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            composable(Screen.SETTINGS.name) {
                SettingsScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}