package com.example.myapplication

import ads_mobile_sdk.h4
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<MyViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
               MyScreen(viewModel)
            }
        }
    }

    override fun onStop() {
        super.onStop()
        try {
            unbindService(viewModel.serviceConnection)
        } catch (e: IllegalArgumentException) {

        }
    }
}

@Composable
fun MyScreen(viewModel: MyViewModel) {
    val context = LocalContext.current
    val count by viewModel.count.collectAsStateWithLifecycle(0)
    val enabled by viewModel.isEnabled.collectAsStateWithLifecycle(true)

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Счет: ${count}",
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { viewModel.startAndBind(context) },
                enabled = enabled
            ) {
                Text("Start")
            }
        }
    }
}