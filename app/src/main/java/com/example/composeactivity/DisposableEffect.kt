package com.example.composeactivity

import android.util.Log
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
fun disposableEffect(){

    var state = remember { mutableStateOf(false) }

    DisposableEffect(key1 = state.value) {

        Log.d("disposableEffect","Started")
        onDispose {
            Log.d("disposableEffect","Clean Disposable")
        }
    }
    Button( onClick = {state.value = !state.value}) {
        Text("Click Me")
    }
}