package com.example.composeactivity

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import kotlinx.coroutines.delay

@Composable
fun RememberUpdatedState() {

    var counter = remember { mutableStateOf(0) }

    LaunchedEffect(key1 = Unit) {
        delay(2000)
        counter.value=10
    }
    Counter(counter.value)
}

@Composable
fun Counter(value: Int) {

    val state = rememberUpdatedState(newValue = value)
    LaunchedEffect(key1 = Unit) {
        delay(5000)
        Log.d("counter<<<", state.value.toString())
    }
    Text(text = value.toString())

}



fun A(){
    Log.d("rememberstate","Hi an A")
}


fun B(){
    Log.d("rememberstate","Hi an B")
}


@Composable
fun RememberState(){
    val state = remember { mutableStateOf(::A) }

    Column {
        Button(onClick ={
            state.value = ::B
        } ) {
            Text("Click me")
        }
    }

LodingScreen(state.value)
}

@Composable
fun LodingScreen(onTimeOut: ()->Unit) {

    val currentTimeOut by rememberUpdatedState(onTimeOut)


    LaunchedEffect(key1 = Unit) {
        delay(5000)
        currentTimeOut()

    }

}
