package com.example.menubarrabaja.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.menubarrabaja.navigation.Screen

@Composable
fun BottomBar(navController: NavController, currentRoute: String?) {

    val screens = listOf(
        Screen.Home,
        Screen.Favorites,
        Screen.Email,
        Screen.Profile,
        Screen.Location
    )

    if (currentRoute != Screen.Location.route) { // 👈 oculta en Location
        NavigationBar {
            screens.forEach { screen ->
                NavigationBarItem(
                    icon = { Icon(screen.icon, contentDescription = null) },
                    label = { Text(screen.title) },
                    selected = currentRoute == screen.route,
                    onClick = {
                        navController.navigate(screen.route)
                    }
                )
            }
        }
    }
}