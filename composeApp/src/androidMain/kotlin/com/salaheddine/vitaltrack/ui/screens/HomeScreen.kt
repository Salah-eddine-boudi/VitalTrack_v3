package com.salaheddine.vitaltrack.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.salaheddine.vitaltrack.ui.components.AppTopBar

@Composable
fun HomeScreen(
    userDisplayName: String,
    onLogout: () -> Unit
) {
    Scaffold(
        topBar = { AppTopBar("VitalTrack — Accueil") }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                "Bienvenue $userDisplayName 👋",
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                "Tu es maintenant connecté avec Firebase.",
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(Modifier.height(16.dp))
            Button(onClick = onLogout) { Text("Se déconnecter") }
        }
    }
}
