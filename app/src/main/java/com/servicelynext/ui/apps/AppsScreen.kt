package com.servicelynext.ui.apps

import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.servicelynext.domain.AppInfo
import com.servicelynext.ui.theme.ServiceLyTheme

@Composable
fun AppsScreen(
    apps: androidx.compose.flow.Flow<List<AppInfo>>,
    onHibernate: (String) -> Unit
) {
    val appList by apps.collectAsState(emptyList())

    ServiceLyTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(text = "Apps") },
                    actions = {
                        IconButton(onClick = { /* search */ }) {
                            Icon(imageVector = Icons.Default.Search, contentDescription = "Search")
                        }
                    }
                )
            }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier.padding(innerPadding),
                contentPadding = PaddingValues(16.dp)
            ) {
                if (appList.isEmpty()) {
                    item {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = Icons.Default.Package,
                                contentDescription = "No apps",
                                modifier = Modifier.size(64.dp),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "No Apps Found",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } else {
                    items(items = appList, key = { it.packageName }) { app ->
                        AppRow(
                            app = app,
                            onHibernate = { onHibernate(it.packageName) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AppRow(app: AppInfo, onHibernate: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { /* app details */ }
                .padding(16.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = app.label, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = "${app.packageName} v${app.versionName}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row {
                    Icon(
                        imageVector = if (app.isHibernated) Icons.Default.Sleeping else Icons.Default.DirectionsRun,
                        contentDescription = null,
                        tint = if (app.isHibernated) Color(0xFFFF9800) else Color(0xFF4CAF50),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (app.isHibernated) "Hibernated" else "Active",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (app.isHibernated) Color(0xFFFF9800) else Color(0xFF4CAF50)
                    )
                }
            }
            IconButton(onClick = onHibernate) {
                Icon(
                    imageVector = Icons.Default.Sleeping,
                    contentDescription = "Hibernate",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
