package com.servicelynext.ui.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.servicelynext.ui.services.ServicesScreen
import com.servicelynext.ui.apps.AppsScreen
import com.servicelynext.ui.rules.RulesScreen
import com.servicelynext.ui.settings.SettingsScreen
import com.servicelynext.ui.theme.ServiceLyTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ServiceLyTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ServiceLyNav()
                }
            }
        }
    }
}

@Composable
fun ServiceLyNav() {
    val navController = rememberNavController()
    val viewModel: MainViewModel = hiltViewModel()

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "services",
            modifier = Modifier.padding(padding)
        ) {
            composable("services") {
                ServicesScreen(services = viewModel.services, onServiceAction = { action, pkg, svc ->
                    when (action) {
                        "start" -> viewModel.startService(pkg, svc)
                        "stop" -> viewModel.stopService(pkg, svc)
                        "freeze" -> viewModel.freezeService(pkg)
                        "unfreeze" -> viewModel.unfreezeService(pkg)
                        "hibernate" -> viewModel.hibernateApp(pkg)
                    }
                }, onRefresh = { viewModel.refreshServices() })
            }
            composable("apps") {
                AppsScreen(apps = viewModel.apps, onHibernate = { pkg -> viewModel.hibernateApp(pkg) })
            }
            composable("rules") {
                RulesScreen(rules = viewModel.rules, onAddRule = { rule -> viewModel.addRule(rule) },
                    onDeleteRule = { id -> viewModel.deleteRule(id) },
                    onToggleRule = { id, enabled -> viewModel.toggleRule(id, enabled) })
            }
            composable("settings") {
                SettingsScreen()
            }
        }
    }
}
