package com.example.menubarrabaja.components

import android.content.Intent
import android.provider.Settings
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MultiFab() {
    var expanded by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Column {

        if (expanded) {

            FloatingActionButton(onClick = {
                val intent = Intent(Intent.ACTION_SEND)
                intent.type = "text/plain"
                intent.putExtra(Intent.EXTRA_TEXT, "Hola desde mi app")
                context.startActivity(intent)
            }) {
                Icon(Icons.Default.Share, contentDescription = "")
            }

            Spacer(modifier = Modifier.height(10.dp))

            FloatingActionButton(onClick = {
                val intent = Intent(Settings.ACTION_LOCALE_SETTINGS)
                context.startActivity(intent)
            }) {
                Icon(Icons.Default.Language, contentDescription = "")
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        FloatingActionButton(onClick = { expanded = !expanded }) {
            Icon(Icons.Default.Add, contentDescription = "")
        }
    }
}