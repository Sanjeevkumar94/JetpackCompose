package com.example.composeactivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

class ModifierDemo03: ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Scaffold { innerPadding ->
                Column(modifier = Modifier.padding(innerPadding)) {
//                    Text( text = "Hello", color = Color.White, modifier = Modifier.background(Color.Blue)
//                        .clickable {  }
//                        .size(200.dp)
//                        .padding(20.dp)
//                        .border(4.dp,Color.Red)
//                        .clip(CircleShape)
//                        .background(Color.Yellow)
//
//
//
//                    )


                    Image(painter =painterResource(id = R.drawable.ic_launcher_background), contentDescription = "",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.size(80.dp).clip(CircleShape).border(2.dp,Color.Red,
                            CircleShape)
                        )
                }
            }
        }


    }




}