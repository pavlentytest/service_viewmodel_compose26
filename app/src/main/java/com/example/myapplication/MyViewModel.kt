package com.example.myapplication

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.IBinder
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map

class MyViewModel : ViewModel() {
    private val _boundService = MutableStateFlow<MyService?>(null)

    val count = _boundService.flatMapLatest { it?.counter ?: MutableStateFlow(0) }
    val isEnabled = _boundService.flatMapLatest { it?.isRunning ?: MutableStateFlow(false) }.map { !it }

    val serviceConnection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
            val binder = service as MyService.LocalBinder
            _boundService.value = binder.getService()
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            _boundService.value = null
        }
    }

    fun startAndBind(context: Context) {
        val intent = Intent(context, MyService::class.java)
        context.startService(intent)
        context.bindService(intent, serviceConnection, Context.BIND_AUTO_CREATE)
    }
}