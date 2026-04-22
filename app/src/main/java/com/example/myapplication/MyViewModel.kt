package com.example.myapplication


import android.content.Context
import android.content.Intent
import androidx.lifecycle.ViewModel

class MyViewModel : ViewModel() {
    val count get() = ServiceManager.count
    val isRunning get() = ServiceManager.isRunning

    fun startService(context: Context) {
        context.startService(Intent(context, MyService::class.java))
    }
}