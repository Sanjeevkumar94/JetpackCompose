package com.example.composeactivity

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true, name = "p1", showSystemUi = true)
@Composable
fun Preview() {
     Scaffold(modifier = Modifier.padding(12.dp)) { innerPadding ->
         val list = getData()
         LazyColumn(modifier = Modifier.padding(innerPadding)) {
             items(getData()) {
                 BlogCategory(it.image, it.title, it.subtitle)
             }
         }
     }



}


@Composable
fun BlogCategory(
    image: Int, title: String, subtitle: String
) {

    val context = LocalContext.current   // <-- Get context

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable {                       // <-- Item click
                Toast
                    .makeText(context, title, Toast.LENGTH_SHORT)
                    .show()
            }
            ,
        elevation = CardDefaults.cardElevation(2.dp)
    ) {

        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(image),
                contentDescription = "",
                modifier = Modifier
                    .padding(8.dp)
                    .size(48.dp)
                    .weight(2f)
            )

            extracted(title, subtitle, modifier = Modifier.weight(8f))
        }

    }
}


@Composable
private fun extracted(title: String, subtitle: String, modifier: Modifier) {
    Column(modifier = modifier) {
        Text(
            text = title,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = subtitle,
            fontWeight = FontWeight.Thin,
            fontSize = 12.sp
        )

    }

}


fun getData(): MutableList<MyModel> {
    val list = mutableListOf<MyModel>()
    list.add(MyModel(R.drawable.baseline_person_24, "Sanj", "Software Eng"))
    list.add(MyModel(R.drawable.baseline_person_24, "Sanj", "Software Eng"))
    list.add(MyModel(R.drawable.baseline_person_24, "Sanj", "Software Eng"))
    list.add(MyModel(R.drawable.baseline_person_24, "Sanj", "Software Eng"))
    list.add(MyModel(R.drawable.baseline_person_24, "Sanj", "Software Eng"))
    list.add(MyModel(R.drawable.baseline_person_24, "Sanj", "Software Eng"))
    list.add(MyModel(R.drawable.baseline_person_24, "Sanj", "Software Eng"))
    list.add(MyModel(R.drawable.baseline_person_24, "Sanj", "Software Eng"))
    list.add(MyModel(R.drawable.baseline_person_24, "Sanj", "Software Eng"))
    list.add(MyModel(R.drawable.baseline_person_24, "Sanj", "Software Eng"))
    list.add(MyModel(R.drawable.baseline_person_24, "Sanj", "Software Eng"))
    list.add(MyModel(R.drawable.baseline_person_24, "Sanj", "Software Eng"))
    list.add(MyModel(R.drawable.baseline_person_24, "Sanj", "Software Eng"))
    list.add(MyModel(R.drawable.baseline_person_24, "Sanj", "Software Eng"))
    list.add(MyModel(R.drawable.baseline_person_24, "Sanj", "Software Eng"))
    return list

}

data class MyModel(val image: Int, val title: String, val subtitle: String)

