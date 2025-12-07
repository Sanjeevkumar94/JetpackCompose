package com.example.composeactivity

import android.annotation.SuppressLint
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import kotlinx.coroutines.delay


@Composable
fun ProduceState(){
    val state = produceState(initialValue = 0,) {
        for(i in 1..10){
            delay(1000)
            value +=1
        }
    }

    Text(text = state.value.toString())

}


@SuppressLint("UnrememberedMutableState")
@Composable
fun DerivedState(){
    val tableOf = remember { mutableStateOf(5) }
    val index = produceState(1) {
        for(i in 1..9){
            delay(1000)
            value +=1
        }
    }


    val message = derivedStateOf {
        "${tableOf.value} * ${index.value} = ${tableOf.value * index.value}"
    }

    Text(text = message.value)

}