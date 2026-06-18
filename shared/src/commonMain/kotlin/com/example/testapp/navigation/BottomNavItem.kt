package com.example.testapp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem(
    val title: String,
    val icon: ImageVector
)


val TOP_LEVEL_DESTINATIONS = mapOf(
    Route.Home to BottomNavItem("Home", Icons.Default.Home),
    Route.Favorite to BottomNavItem("Favorite", Icons.Default.Favorite),
    Route.Settings to BottomNavItem("Settings", Icons.Default.Settings)
)