package com.example.menubarrabaja.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Favorites : Screen("favorites", "Favorites", Icons.Default.Favorite)
    object Email : Screen("email", "Email", Icons.Default.Email)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
    object Location : Screen("location", "Location", Icons.Default.LocationOn)
}