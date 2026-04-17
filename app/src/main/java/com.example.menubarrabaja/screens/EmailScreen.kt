package com.example.menubarrabaja.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.menubarrabaja.components.ScreenContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.res.stringResource
import com.example.menubarrabaja.R

@Composable
fun EmailScreen() {
    ScreenContainer(
        text = stringResource(R.string.email),
        icon = Icons.Default.Email,
        color = Color(0xFF4CAF50)
    )
}