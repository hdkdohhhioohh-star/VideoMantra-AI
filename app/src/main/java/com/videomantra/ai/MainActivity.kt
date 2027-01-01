package com.videomantra.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VideoMantraApp()
        }
    }
}

@Composable
fun VideoMantraApp() {
    var prompt by remember { mutableStateOf("") }
    var language by remember { mutableStateOf("Hindi") }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF101020)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(35.dp))

                Text(
                    "VideoMantra AI",
                    fontSize = 30.sp,
                    color = Color(0xFFFFC247)
                )

                Text(
                    "Create Amazing AI Videos",
                    color = Color.White
                )

                Spacer(Modifier.height(35.dp))

                Text("Select Language", color = Color.White)

                Row {
                    Button(onClick = { language = "Hindi" }) {
                        Text("हिंदी")
                    }
                    Spacer(Modifier.width(12.dp))
                    Button(onClick = { language = "English" }) {
                        Text("English")
                    }
                }

                Spacer(Modifier.height(25.dp))

                Text("Describe Your Video", color = Color.White)

                Spacer(Modifier.height(12.dp))

                Surface(
                    color = Color.White,
                    shape = MaterialTheme.shapes.medium
                ) {
                    BasicTextField(
                        value = prompt,
                        onValueChange = { prompt = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                            .padding(15.dp),
                        decorationBox = { inner ->
                            Box {
                                if (prompt.isEmpty()) {
                                    Text("Write your video story here...")
                                }
                                inner()
                            }
                        }
                    )
                }

                Spacer(Modifier.height(25.dp))

                Button(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Generate AI Video")
                }

                Spacer(Modifier.height(20.dp))

                Text(
                    "VideoMantra AI | Free Video Creator",
                    color = Color.LightGray
                )
            }
        }
    }
}
