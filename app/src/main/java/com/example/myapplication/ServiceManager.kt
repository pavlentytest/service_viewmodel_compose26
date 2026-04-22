package com.example.myapplication

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

object ServiceManager {
    var count by mutableIntStateOf(0)
    var isRunning by mutableStateOf(false)

    fun update(newCount: Int, running: Boolean) {
        count = newCount
        isRunning = running
    }
}