package com.servicelynext.ui.services

import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.weight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.servicelynext.domain.ServiceInfo
import com.servicelynext.ui.theme.ServiceLyTheme

@Composable
fun ServicesScreen(
    services: androidx.compose.flow.Flow<List<ServiceInfo>>,
    onServiceAction: (action: String, packageName: String, serviceName: String) -> Unit,
    onRefresh: () -> Unit
) {
    val serviceList by services.collectAsState(emptyList())

    ServiceLyTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(text = "Services") },
                    actions = {
                        IconButton(onClick = onRefresh) {
                            Icon(imageVector = Icons.Default.Refresh, contentDescription = "Refresh")
                        }
                    }
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { /* Add service dialog */ },
                    icon = { Icon(imageVector = Icons.Default.Add, contentDescription = "Add") }
                )
            }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier.padding(innerPadding),
                contentPadding = PaddingValues(16.dp)
            ) {
                if (serviceList.isEmpty()) {
                    item {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = Icons.Default.Devices,
                                contentDescription = "No services",
                                modifier = Modifier.size(64.dp),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "No Services Found",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "Install apps to see their services here",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } else {
                    items(items = serviceList, key = { it.packageName + it.serviceName }) { service ->
                        ServiceRow(
                            service = service,
                            onAction = { action -> onServiceAction(action, service.packageName, service.serviceName) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ServiceRow(service: ServiceInfo, onAction: (String) -> Unit) {
    val statusColor = when {
        service.isRunning -> MaterialTheme.colorScheme.primary
        service.isFrozen -> Color(0xFFFF9800)
        service.isEnabled -> MaterialTheme.colorScheme.onSurface
        else -> Color(0xFF9E9E9E)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { /* toggle */ }
                .padding(16.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = service.label, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = service.packageName,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row {
                    val statusText = when {
                        service.isRunning -> "Running"
                        service.isFrozen -> "Frozen"
                        service.isEnabled -> "Enabled"
                        else -> "Stopped"
                    }
                    Icon(
                        imageVector = if (service.isRunning) Icons.Default.CheckCircle else Icons.Default.Circle,
                        contentDescription = null,
                        tint = statusColor,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = statusText,
                        style = MaterialTheme.typography.labelSmall,
                        color = statusColor
                    )
                }
            }
            Column(horizontalAlignment = Alignment.End) {
                if (service.isRunning) {
                    IconButton(onClick = { onAction("stop") }) {
                        Icon(imageVector = Icons.Default.Stop, contentDescription = "Stop", tint = MaterialTheme.colorScheme.error)
                    }
                } else {
                    IconButton(onClick = { onAction("start") }) {
                        Icon(imageVector = Icons.Default.PlayArrow, contentDescription = "Start", tint = MaterialTheme.colorScheme.primary)
                    }
                }
                if (service.isFrozen) {
                    IconButton(onClick = { onAction("unfreeze") }) {
                        Icon(imageVector = Icons.Default.LockOpen, contentDescription = "Unfreeze")
                    }
                } else {
                    IconButton(onClick = { onAction("freeze") }) {
                        Icon(imageVector = Icons.Default.Lock, contentDescription = "Freeze")
                    }
                }
                IconButton(onClick = { onAction("hibernate") }) {
                    Icon(imageVector = Icons.Default.Bedtime, contentDescription = "Hibernate")
                }
            }
        }
    }
}
