package com.servicelynext.ui.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.remember
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Accessibility
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.servicelynext.ui.theme.ServiceLyTheme

@Composable
fun SettingsScreen() {
    var darkTheme by remember { mutableStateOf(false) }
    var dynamicColor by remember { mutableStateOf(true) }
    var notifications by remember { mutableStateOf(true) }
    var autoStart by remember { mutableStateOf(false) }
    var aggressiveHibernate by remember { mutableStateOf(false) }
    var batterySaver by remember { mutableStateOf(false) }

    ServiceLyTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(text = "Settings") }
                )
            }
        ) { innerPadding ->
            androidx.compose.foundation.lazy.LazyColumn(
                modifier = Modifier.padding(innerPadding),
                contentPadding = PaddingValues(16.dp)
            ) {
                item {
                    Text(
                        text = "General",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = "Theme",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Row {
                                Switch(
                                    checked = dynamicColor,
                                    onCheckedChange = { dynamicColor = it }
                                )
                                Text(text = "Dynamic Color (Material You)")
                            }
                            Row {
                                Switch(
                                    checked = darkTheme,
                                    onCheckedChange = { darkTheme = it }
                                )
                                Text(text = "Dark Theme")
                            }
                        }
                    }
                }
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = "Behavior",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Row {
                                Switch(
                                    checked = autoStart,
                                    onCheckedChange = { autoStart = it }
                                )
                                Text(text = "Auto Start on Boot")
                            }
                            Row {
                                Switch(
                                    checked = aggressiveHibernate,
                                    onCheckedChange = { aggressiveHibernate = it }
                                )
                                Text(text = "Aggressive Hibernate")
                            }
                            Text(
                                text = "More aggressive app hibernation for battery savings",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(start = 48.dp)
                            )
                            Row {
                                Switch(
                                    checked = batterySaver,
                                    onCheckedChange = { batterySaver = it }
                                )
                                Text(text = "Battery Saver Mode")
                            }
                        }
                    }
                }
                item {
                    Text(
                        text = "Permissions",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = "Accessibility Service",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "Required for advanced service management",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row {
                                Icon(
                                    imageVector = Icons.Default.Accessibility,
                                    contentDescription = null
                                )
                                Text(text = "Open Accessibility Settings")
                            }
                        }
                    }
                }
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = "About",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "ServiceLy Next v1.0.0",
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Text(
                                text = "Advanced service management with Material 3 Expressive",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}
