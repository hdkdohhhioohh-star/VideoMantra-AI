package com.videomantra.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DarkBg = Color(0xFF10111A)
private val CardBg = Color(0xFF202230)
private val Gold = Color(0xFFFFC247)
private val White = Color.White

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
    var status by remember { mutableStateOf("Ready to create your video") }

    MaterialTheme {
        Scaffold(
            containerColor = DarkBg
        ) { padding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp)
            ) {

                Text(
                    "VIDEO MANTRA",
                    color = Gold,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Text(
                    "AI VIDEO CREATOR",
                    color = White,
                    fontSize = 13.sp
                )

                Spacer(Modifier.height(28.dp))

                Text(
                    "Create Your Video",
                    color = White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "Turn your ideas into amazing videos",
                    color = Color.LightGray,
                    fontSize = 14.sp
                )

                Spacer(Modifier.height(22.dp))

                FeatureCard(
                    "01  Script to Video",
                    "Write your story and prepare video scenes"
                )

                FeatureCard(
                    "02  Hindi Voiceover",
                    "Prepare narration using Hindi text-to-speech"
                )

                FeatureCard(
                    "03  AI Scenes",
                    "Plan visual scenes for your video"
                )

                FeatureCard(
                    "04  Background Music",
                    "Choose music for your video"
                )

                FeatureCard(
                    "05  Video Export",
                    "Prepare your final video file"
                )

                Spacer(Modifier.height(24.dp))

                Text(
                    "Your Video Script",
                    color = Gold,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(10.dp))

                OutlinedTextField(
                    value = prompt,
                    onValueChange = {
                        prompt = it
                        status = "Script updated"
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp),
                    placeholder = {
                        Text("यहाँ अपनी वीडियो की कहानी लिखें...")
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = White,
                        unfocusedTextColor = White,
                        focusedBorderColor = Gold,
                        unfocusedBorderColor = Color.Gray,
                        focusedPlaceholderColor = Color.Gray,
                        unfocusedPlaceholderColor = Color.Gray,
                        cursorColor = Gold
                    )
                )

                Spacer(Modifier.height(18.dp))

                Text(
                    "Select Language",
                    color = White,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = { language = "Hindi" },
                        colors = ButtonDefaults.buttonColors(
                            containerColor =
                                if (language == "Hindi") Gold else CardBg,
                            contentColor =
                                if (language == "Hindi") DarkBg else White
                        )
                    ) {
                        Text("हिंदी")
                    }

                    Button(
                        onClick = { language = "English" },
                        colors = ButtonDefaults.buttonColors(
                            containerColor =
                                if (language == "English") Gold else CardBg,
                            contentColor =
                                if (language == "English") DarkBg else White
                        )
                    ) {
                        Text("English")
                    }
                }

                Spacer(Modifier.height(22.dp))

                Button(
                    onClick = {
                        status = if (prompt.isBlank()) {
                            "पहले अपनी वीडियो की कहानी लिखें।"
                        } else {
                            "Script ready! Language: $language"
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Gold,
                        contentColor = DarkBg
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        "Prepare My Video",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(Modifier.height(15.dp))

                Text(
                    status,
                    color = Gold,
                    fontSize = 14.sp
                )

                Spacer(Modifier.height(30.dp))

                Text(
                    "VideoMantra AI | Free Video Creator",
                    color = Color.LightGray,
                    fontSize = 12.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
    }
}

@Composable
fun FeatureCard(
    title: String,
    description: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardBg
        )
    ) {
        Column(
            modifier = Modifier.padding(17.dp)
        ) {
            Text(
                title,
                color = Gold,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(5.dp))

            Text(
                description,
                color = Color.LightGray,
                fontSize = 13.sp
            )
        }
    }
}
