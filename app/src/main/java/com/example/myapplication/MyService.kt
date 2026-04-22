package com.example.myapplication

import android.app.Service
import android.content.Intent
import android.os.Binder
import android.os.IBinder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch


class MyService : Service() {
    val counter = MutableStateFlow(0)
    val isRunning = MutableStateFlow(false)

    private val scope = CoroutineScope(Dispatchers.Default)

    inner class LocalBinder : Binder() {
        fun getService(): MyService = this@MyService
    }

    override fun onBind(intent: Intent?): IBinder = LocalBinder()

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startCounting()
        return START_NOT_STICKY
    }

    private fun startCounting() {
        scope.launch {
            isRunning.value = true
            for (i in 1..10) {
                delay(1000)
                counter.value = i
            }
            isRunning.value = false
            stopSelf()
        }
    }
}