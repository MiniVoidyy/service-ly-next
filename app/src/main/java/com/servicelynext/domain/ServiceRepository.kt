package com.servicelynext.domain

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

interface ServiceRepository {
    fun getServices(): Flow<List<ServiceInfo>>
    fun getApps(): Flow<List<AppInfo>>
    fun getRules(): Flow<List<AutoRule>>
    fun getServiceActions(): Flow<List<ServiceAction>>
    fun getBatteryStats(): Flow<List<BatteryStats>>

    suspend fun startService(packageName: String, serviceName: String): Boolean
    suspend fun stopService(packageName: String, serviceName: String): Boolean
    suspend fun freezeService(packageName: String): Boolean
    suspend fun unfreezeService(packageName: String): Boolean
    suspend fun disableService(packageName: String, serviceName: String): Boolean
    suspend fun enableService(packageName: String, serviceName: String): Boolean
    suspend fun hibernateApp(packageName: String): Boolean
    suspend fun wakeApp(packageName: String): Boolean
    suspend fun clearCache(packageName: String): Boolean

    suspend fun addRule(rule: AutoRule): String
    suspend fun updateRule(rule: AutoRule): Boolean
    suspend fun deleteRule(ruleId: String): Boolean
    suspend fun toggleRule(ruleId: String, enabled: Boolean): Boolean

    suspend fun refreshServices()
    suspend fun exportRules(): String
    suspend fun importRules(json: String): Boolean
}

class InMemoryServiceRepository : ServiceRepository {

    private val _services = MutableStateFlow<List<ServiceInfo>>(emptyList())
    override val getServices: Flow<List<ServiceInfo>> = _services

    private val _apps = MutableStateFlow<List<AppInfo>>(emptyList())
    override val getApps: Flow<List<AppInfo>> = _apps

    private val _rules = MutableStateFlow<List<AutoRule>>(emptyList())
    override val getRules: Flow<List<AutoRule>> = _rules

    private val _actions = MutableStateFlow<List<ServiceAction>>(emptyList())
    override val getServiceActions: Flow<List<ServiceAction>> = _actions

    private val _batteryStats = MutableStateFlow<List<BatteryStats>>(emptyList())
    override val getBatteryStats: Flow<List<BatteryStats>> = _batteryStats

    override suspend fun startService(packageName: String, serviceName: String): Boolean {
        return true
    }

    override suspend fun stopService(packageName: String, serviceName: String): Boolean {
        return true
    }

    override suspend fun freezeService(packageName: String): Boolean {
        return true
    }

    override suspend fun unfreezeService(packageName: String): Boolean {
        return true
    }

    override suspend fun disableService(packageName: String, serviceName: String): Boolean {
        return true
    }

    override suspend fun enableService(packageName: String, serviceName: String): Boolean {
        return true
    }

    override suspend fun hibernateApp(packageName: String): Boolean {
        return true
    }

    override suspend fun wakeApp(packageName: String): Boolean {
        return true
    }

    override suspend fun clearCache(packageName: String): Boolean {
        return true
    }

    override suspend fun addRule(rule: AutoRule): String {
        return rule.id
    }

    override suspend fun updateRule(rule: AutoRule): Boolean {
        return true
    }

    override suspend fun deleteRule(ruleId: String): Boolean {
        return true
    }

    override suspend fun toggleRule(ruleId: String, enabled: Boolean): Boolean {
        return true
    }

    override suspend fun refreshServices() {}

    override suspend fun exportRules(): String = "[]"
    override suspend fun importRules(json: String): Boolean = true
}
