package com.example.composeactivity

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import kotlinx.coroutines.delay


@Composable
fun LaunchedAffectCounter() {

    var count = remember { mutableStateOf(3) }
    var key = count.value%3==0
    LaunchedEffect(key1 = key) {
        Log.d("counter<<<<", count.value.toString())
    }

    Column {
        Button(onClick = { count.value = 3}
        ) {
            Text(text = "Click me")

        }
    }

}

@Composable
fun LaunchedAffec(){

    val counter = remember { mutableStateOf(0) }

    LaunchedEffect(key1=Unit) {
        Log.d("lauchedAffect","Started")

        try {
            for ( i in 1..10){
                counter.value++
                delay(1000)
            }
        }catch (e:Exception){
            Log.d("lauchedAffect","Error:$e")
        }

    }

    var text = "Counter is Running ${counter.value}"

    if(counter.value==10){
        text="Counter is finished"
    }

    Text(text = text)
}