package com.example.skycast.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    object Today : BottomNavItem(
        route = "home",
        label = "Today",
        icon = Icons.Default.Home
    )

    object Forecast : BottomNavItem(
        route = "forecast",
        label = "Forecast",
        icon = Icons.Default.CalendarToday
    )

    object Cities : BottomNavItem(
        route = "cities",
        label = "Cities",
        icon = Icons.Default.LocationCity
    )

    object Settings : BottomNavItem(
        route = "settings",
        label = "Settings",
        icon = Icons.Default.Settings
    )
}