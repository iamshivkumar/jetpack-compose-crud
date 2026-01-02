package com.example.crud.ui.demo

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


@Composable
fun CoroutineDemoScreen() {
    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(onClick = {
            coroutineScope.launch(Dispatchers.Main) {
                Log.d("CoroutineDemo", "Main thread: ${Thread.currentThread().name}")
            }
        }) {
            Text("Run on Main Thread")
        }

        Button(onClick = {
            coroutineScope.launch(Dispatchers.IO) {
                Log.d("CoroutineDemo", "IO thread: ${Thread.currentThread().name}")
            }
        }) {
            Text("Run on IO Thread")
        }

        Button(onClick = {
            coroutineScope.launch(Dispatchers.Default) {
                // simulate CPU work
                val sum = (1..1_000_000).sum()
                Log.d("CoroutineDemo", "Default thread: ${Thread.currentThread().name}, sum=$sum")
            }
        }) {
            Text("Run on Default Thread")
        }
    }
}
