package com.example.composeactivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composeactivity.ui.theme.ComposeActivityTheme

class MainActivity01 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ComposeActivityTheme {
                Recomposable()

            }
        }
    }

    @Composable
    fun ColumnChanges() {
        Scaffold { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                , // 👈 apply scaffold's inner padding
                     verticalArrangement = Arrangement.spacedBy(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "A",
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Bold,
                    color = Color.Red,
                    fontSize = 36.sp,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "B",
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
    private fun RowChanges(){
        Scaffold {
            innerPadding ->

            Row( modifier = Modifier.padding(innerPadding).fillMaxSize(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                Text(
                    text = "A",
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
    private fun BoxChanges(){

        Scaffold {
                innerPadding ->


            Box(modifier = Modifier.padding(innerPadding)){
                Text(
                    text = "A",
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Bold,
                    color = Color.Red,
                    fontSize = 36.sp,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "B",
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Bold,
                    color = Color.Red,
                    fontSize = 36.sp,
                    textAlign = TextAlign.Center
                )
            }
        }

    }

    @Preview(showBackground = true, name = "p1", showSystemUi = true)
    @Composable
    private fun PreviewFunction() {

    }
}
