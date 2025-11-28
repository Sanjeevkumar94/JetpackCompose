package com.example.composeactivity

import android.util.Log
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember


@Composable
fun Recomposable(){
    val state = remember { mutableStateOf(0.0) }
    Log.d("Rec<<<<","Initial Composition")
    Button(
        onClick = {
            state.value = Math.random()
        }
    ) {
        Text( text = state.value.toString())
        Log.d("Rec<<<<","Initial Composition and Recomposition")

    }

}