package com.servicelynext.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.servicelynext.domain.ServiceRepository
import com.servicelynext.domain.AutoRule
import com.servicelynext.domain.ServiceInfo
import com.servicelynext.domain.AppInfo
import com.servicelynext.domain.ServiceAction
import com.servicelynext.domain.BatteryStats
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: ServiceRepository
) : ViewModel() {

    val services: StateFlow<List<ServiceInfo>> = repository.getServices()
        .stateIn(viewModelScope, started = kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000), initialValue = emptyList())

    val apps: StateFlow<List<AppInfo>> = repository.getApps()
        .stateIn(viewModelScope, started = kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000), initialValue = emptyList())

    val rules: StateFlow<List<AutoRule>> = repository.getRules()
        .stateIn(viewModelScope, started = kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000), initialValue = emptyList())

    val actions: StateFlow<List<ServiceAction>> = repository.getServiceActions()
        .stateIn(viewModelScope, started = kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000), initialValue = emptyList())

    val batteryStats: StateFlow<List<BatteryStats>> = repository.getBatteryStats()
        .stateIn(viewModelScope, started = kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000), initialValue = emptyList())

    fun refreshServices() {
        viewModelScope.launch {
            repository.refreshServices()
        }
    }

    fun startService(packageName: String, serviceName: String) {
        viewModelScope.launch {
            repository.startService(packageName, serviceName)
        }
    }

    fun stopService(packageName: String, serviceName: String) {
        viewModelScope.launch {
            repository.stopService(packageName, serviceName)
        }
    }

    fun freezeService(packageName: String) {
        viewModelScope.launch {
            repository.freezeService(packageName)
        }
    }

    fun unfreezeService(packageName: String) {
        viewModelScope.launch {
            repository.unfreezeService(packageName)
        }
    }

    fun hibernateApp(packageName: String) {
        viewModelScope.launch {
            repository.hibernateApp(packageName)
        }
    }

    fun addRule(rule: AutoRule) {
        viewModelScope.launch {
            repository.addRule(rule)
        }
    }

    fun deleteRule(ruleId: String) {
        viewModelScope.launch {
            repository.deleteRule(ruleId)
        }
    }

    fun toggleRule(ruleId: String, enabled: Boolean) {
        viewModelScope.launch {
            repository.toggleRule(ruleId, enabled)
        }
    }
}
