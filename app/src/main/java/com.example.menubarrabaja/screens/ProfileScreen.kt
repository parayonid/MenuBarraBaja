package com.example.menubarrabaja.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.menubarrabaja.components.ScreenContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.res.stringResource
import com.example.menubarrabaja.R

@Composable
fun ProfileScreen() {
    ScreenContainer(
        text = stringResource(R.string.profile),
        icon = Icons.Default.Person,
        color = Color.Magenta
    )
}