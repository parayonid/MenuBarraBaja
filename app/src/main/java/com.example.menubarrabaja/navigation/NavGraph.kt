package com.example.menubarrabaja.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.menubarrabaja.screens.*

@Composable
fun NavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {

        composable(Screen.Home.route) { HomeScreen() }
        composable(Screen.Favorites.route) { FavoritesScreen() }
        composable(Screen.Email.route) { EmailScreen() }
        composable(Screen.Profile.route) { ProfileScreen() }
        composable(Screen.Location.route) { LocationScreen() }
    }
}