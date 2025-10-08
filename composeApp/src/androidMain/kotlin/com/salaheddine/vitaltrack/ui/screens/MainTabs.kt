package com.salaheddine.vitaltrack.ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.ui.graphics.vector.ImageVector

enum class MainTab(val label: String, val icon: ImageVector) {
    HOME("Page d’accueil", Icons.Filled.Home),
    PAGES("Pages", Icons.Filled.List),
    COUNTERS("Compteurs", Icons.Filled.Favorite), // provisoire
    BMI("BMI", Icons.Filled.Info)                 // provisoire
}
