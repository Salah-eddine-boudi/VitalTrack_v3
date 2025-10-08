package com.salaheddine.vitaltrack.ui.screens

import com.salaheddine.vitaltrack.ui.screens.HomeScreen
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleNavBar(
    userDisplayName: String,
    onLogout: () -> Unit
) {
    var current by remember { mutableStateOf(MainTab.HOME) }

    Scaffold(
        topBar = {
            TopAppBar( // ✅ remplace SmallTopAppBar
                title = { Text(current.label, textAlign = TextAlign.Center) },
                actions = {
                    IconButton(onClick = onLogout) {
                        Icon(Icons.Filled.ExitToApp, contentDescription = "Se déconnecter")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                MainTab.values().forEach { tab ->
                    NavigationBarItem(
                        selected = current == tab,
                        onClick = { current = tab },
                        icon = { Icon(tab.icon, contentDescription = tab.label) },
                        label = { Text(tab.label) }
                    )
                }
            }
        }
    ) { padding ->
        // Contenu minimal : juste le titre de la page au centre
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            when (current) {
                MainTab.HOME     -> HomeScreen(
                    userDisplayName = userDisplayName,
                    onLogout = onLogout
                )
                MainTab.PAGES    -> PagesPage()
                MainTab.COUNTERS -> CountersPage()
                MainTab.BMI      -> BMIPage()
            }
        }
    }
}

/* ——— Pages minimales (renommées pour éviter le conflit avec ton autre HomeScreen) ——— */


@Composable
fun PagesPage() {
    Text(text = "Pages", style = MaterialTheme.typography.headlineMedium)
}

@Composable
fun CountersPage() {
    Text(text = "Compteurs", style = MaterialTheme.typography.headlineMedium)
}

@Composable
fun BMIPage() {
    Text(text = "BMI", style = MaterialTheme.typography.headlineMedium)
}
