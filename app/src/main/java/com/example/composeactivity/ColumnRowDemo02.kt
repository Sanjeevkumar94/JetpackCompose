package com.example.composeactivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class ColumnRowDemo02 : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Scaffold { innerPadding ->
                Column(modifier = Modifier.padding(innerPadding)) {
                    ListViewItem(R.drawable.ic_launcher_background, "Sanjeev", "Software Engineer")
                    ListViewItem(R.drawable.ic_launcher_background, "Sanjeev", "Software Engineer")
                    ListViewItem(R.drawable.ic_launcher_background, "Sanjeev", "Software Engineer")
                    ListViewItem(R.drawable.ic_launcher_background, "Sanjeev", "Software Engineer")
                    ListViewItem(R.drawable.ic_launcher_background, "Sanjeev", "Software Engineer")
                }
            }
        }
    }

    @Composable
    fun ListViewItem(imgId: Int, name: String, occupation: String) {
        Row(modifier = Modifier.padding(10.dp)) {
            Image(
                painter = painterResource(imgId),
                contentDescription = "",
                modifier = Modifier.size(50.dp)
            )

            Column(modifier = Modifier.padding(start = 10.dp)) {
                Text(
                    text = name,
                    fontStyle = FontStyle.Italic,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = occupation,
                    fontStyle = FontStyle.Italic,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
