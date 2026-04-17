package com.example.menubarrabaja.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.menubarrabaja.components.ScreenContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.res.stringResource
import com.example.menubarrabaja.R

@Composable
fun HomeScreen() {
    ScreenContainer(
        text = stringResource(R.string.home),
        icon = Icons.Default.Home,
        color = Color(0xFF2196F3)
    )
}


