package com.example.taskhabittracker

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    darkMode: Boolean,
    onToggleDarkMode: () -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Settings") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("Dark theme")
                    Text("Switch between light and dark mode", style = MaterialTheme.typography.bodySmall)
                }
                Switch(
                    checked = darkMode,
                    onCheckedChange = { onToggleDarkMode() }
                )
            }

            Divider()

            Text("Privacy", style = MaterialTheme.typography.titleMedium)
            Text(
                "This app stores your tasks and habits only on your device. " +
                        "No personal data is collected, shared, or sent to any server.",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}