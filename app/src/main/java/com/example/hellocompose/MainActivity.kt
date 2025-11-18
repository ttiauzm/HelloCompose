package com.example.hellocompose

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hellocompose.ui.theme.HelloComposeTheme
import androidx.core.view.WindowCompat.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HelloComposeTheme {
                Scaffold (modifier = Modifier.fillMaxSize()) { innerPadding ->
                    //UI yang mencakup semua activity
//                    HelloCompose()

//                    //reusable
//                    Column(modifier = Modifier
//                        .fillMaxSize()
//                    ) {
//
//                        CountView(Modifier.weight(1f))
//
//                        CountView()
//                    }
                    CountView()
                }
            }
        }
    }
}

@Composable
fun CountView() {

    //get current context
    var ctx = LocalContext.current

    var count by rememberSaveable { mutableStateOf(0) }



    Column(modifier = Modifier.fillMaxWidth().padding(12.dp, 24.dp)) {
        Box(modifier = Modifier
            .fillMaxWidth()
            .weight(1f),
            contentAlignment = Alignment.Center) {
            Text(
                text = "Count: ${count}",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = { count++ },
                modifier = Modifier
                    .weight(1f)
            ) {
                Text(
                    text = "Count",
                    fontSize = 18.sp
                )
            }

            Button(
                onClick = { count-- },
                modifier = Modifier
                    .weight(1f)
            ) {
                Text(
                    text = "Degrade",
                    fontSize = 18.sp
                )
            }
        }

        Button(
            onClick = {
                Toast.makeText(
                    ctx,
                    "Count ${count}",
                    Toast.LENGTH_SHORT
                ).show()
            },
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Text(
                text = "Toast",
                fontSize = 18.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CountPreview() {
    CountView()
}

@Composable
fun HelloCompose() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center) {

        var number = 5
        var text = "Nilai Bagus"
        if (number <= 5) {
            text = "Nilai Jelek"
        }

        Text(
            text = "Hello Compose World! ${number}",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HelloPreview() {
    HelloCompose()
}