package com.example.composeactivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composeactivity.ui.theme.ComposeActivityTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)



        setContent {
            App()
        }
    }


    @Composable
    fun App() {

        var theme = remember { mutableStateOf(false) }
        ComposeActivityTheme(darkTheme = theme.value) {
            Scaffold { innerPadding ->
                Column(modifier = Modifier.padding(innerPadding)) {

                    Column() {
                        Text(text = "Hello", style = MaterialTheme.typography.titleLarge)
                        Spacer(modifier = Modifier.height(10.dp))
                        Button(onClick = {
                            theme.value = !theme.value
                        }, ) {
                            Text("Change Theme")
                        }
                    }

                }

            }

        }


    }


    @Composable
    @Preview(showBackground = true, name = "p1", showSystemUi = true)
    private fun PreviewFunction() {

    }

}
