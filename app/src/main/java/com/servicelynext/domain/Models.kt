package com.servicelynext.domain

data class ServiceInfo(
    val packageName: String,
    val serviceName: String,
    val label: String,
    val isRunning: Boolean = false,
    val isEnabled: Boolean = true,
    val isFrozen: Boolean = false,
    val isSystem: Boolean = false,
    val batteryDrain: Double = 0.0,
    val lastStart: Long = 0,
    val uid: Int = 0
)

data class AppInfo(
    val packageName: String,
    val label: String,
    val versionName: String = "",
    val versionCode: Int = 0,
    val isSystem: Boolean = false,
    val isHibernated: Boolean = false,
    val installTime: Long = 0,
    val lastUsed: Long = 0,
    val iconResId: Int = 0
)

data class AutoRule(
    val id: String = java.util.UUID.randomUUID().toString(),
    val name: String,
    val trigger: TriggerType,
    val action: ActionType,
    val condition: Condition? = null,
    val isEnabled: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
    val lastTriggered: Long = 0,
    val triggerCount: Int = 0
)

enum class TriggerType {
    SCREEN_OFF, SCREEN_ON, CHARGING, BATTERY_LOW, TIME_BASED, APP_LAUNCH, BOOT_COMPLETED, NETWORK_CHANGE
}

enum class ActionType {
    START_SERVICE, STOP_SERVICE, FREEZE_SERVICE, UNFREEZE_SERVICE, HIBERNATE_APP, WAKE_APP,
    DISABLE_SERVICE, ENABLE_SERVICE, SET_BATTERY_SAVER, CLEAR_CACHE
}

data class Condition(
    val batteryLevel: Int? = null,
    val timeStart: Int? = null,
    val timeEnd: Int? = null,
    val daysOfWeek: Set<Int> = emptySet()
)

data class ServiceAction(
    val type: ActionType,
    val targetPackage: String,
    val targetService: String? = null,
    val timestamp: Long = System.currentTimeMillis(),
    val success: Boolean = true,
    val errorMessage: String? = null
)

data class BatteryStats(
    val packageName: String,
    val drainPercent: Double,
    val activeTime: Long,
    val wakeLocks: Int
)
