package com.example.myapplication

import android.app.Service
import android.content.Intent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


class MyService : Service() {
    private val scope = CoroutineScope(Dispatchers.Default)

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        scope.launch {
            ServiceManager.update(0, true)
            for (i in 1..10) {
                delay(1000)
                ServiceManager.update(i, true)
            }
            ServiceManager.update(0, false)
            stopSelf()
        }
        return START_NOT_STICKY
    }
    override fun onBind(intent: Intent?) = null
}