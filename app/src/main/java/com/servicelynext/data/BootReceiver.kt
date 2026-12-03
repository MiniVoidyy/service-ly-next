package com.servicelynext.data

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action == "android.intent.action.BOOT_COMPLETED") {
            Log.d("ServiceLyNext", "Boot completed - starting service monitor")
            val serviceIntent = Intent(context, ServiceMonitorService::class.java)
            context.startService(serviceIntent)
        }
    }
}
