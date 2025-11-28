package com.example.composeactivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class LazyColumn04: ComponentActivity()  {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Scaffold(modifier = Modifier.padding(12.dp)) { innerPadding ->
                val list = getData()
                LazyColumn(modifier = Modifier.padding(innerPadding)) {
                    items(getData()) {
                        BlogCategory(it.image, it.title, it.subtitle)
                    }
                }
            }
        }
    }
}