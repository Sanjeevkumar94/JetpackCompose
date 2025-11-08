package com.example.composeactivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.example.composeactivity.ui.theme.ComposeActivityTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ComposeActivityTheme {
                TextFieldChanges()

            }
        }
    }

    @Composable
    fun TextViewChanges(name: String) {
        Scaffold { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding) // 👈 apply scaffold's inner padding
            ) {
                Text(
                    text = "Hello $name",
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Bold,
                    color = Color.Red,
                    fontSize = 36.sp,
                    textAlign = TextAlign.Center
                )
            }
        }



    }

    @Composable
    fun ImageViewChanges(){

        Scaffold { innnerPadding->
            Column( modifier = Modifier.padding(innnerPadding)) {

                Image(painter = painterResource(R.drawable.ic_launcher_background),
                      contentDescription = "My Image",
                      colorFilter = ColorFilter.tint(Color.Red),
                      contentScale = ContentScale.Crop
                    )

            }

        }
    }

    @Composable
    fun ButtonChanges(){

        Scaffold { innerPaddingg->
            Column(modifier = Modifier.padding(innerPaddingg)) {
                Button(
                   onClick = { },
                    colors = ButtonDefaults.buttonColors(
                        contentColor = Color.White,

                    ),
                    enabled = false
                ) {
                    Text("Click Me")
//                    Image(painter = painterResource(R.drawable.ic_launcher_background), contentDescription = "Dummy")
                }
            }

        }
    }

    @Composable
    fun TextFieldChanges(){


        val state = remember { mutableStateOf("") }
        Scaffold {innerPadding->
            Column(modifier = Modifier.padding(innerPadding)) {
                TextField( value =state.value , onValueChange = { state.value = it}, label ={
                    Text(text = "Enter Name")
                })
            }

        }

    }



    @Preview(showBackground = true, name = "p1", showSystemUi = true)
    @Composable
    private fun PreviewFunction() {
        TextFieldChanges()
    }
}
