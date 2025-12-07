package com.example.composeactivity

import android.util.Log
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@Composable
fun RememberCoroutineScope(){

    var counter = remember {  mutableStateOf(0)}
    var scope = rememberCoroutineScope()

    Text("Counter value is ${counter.value}")
    Button(onClick = {
        scope.launch {
            try {
                for (i in 1..10){
                    counter.value++
                    delay(1000)
                }
            }catch (
                e:Exception
            ){
                Log.d("error",e.message.toString())
            }

        }

    }) {
        Text(text = "Start")
    }

}

