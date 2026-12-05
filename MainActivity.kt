package com.cineai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF0B0D12)
private val Panel = Color(0xFF171B25)
private val Accent = Color(0xFF8B7CFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CineAIApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CineAIApp() {
    var prompt by remember { mutableStateOf("") }
    var style by remember { mutableStateOf("Cinematic") }
    var length by remember { mutableStateOf("60 seconds") }
    var shape by remember { mutableStateOf("Vertical 9:16") }
    var message by remember { mutableStateOf("Enter a story idea to prepare your video.") }
    var isPreview by remember { mutableStateOf(false) }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Accent,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Column(
            modifier = Modifier.fillMaxSize().background(Bg)
                .verticalScroll(rememberScrollState()).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Movie, contentDescription = null, tint = Accent,
                    modifier = Modifier.size(34.dp))
                Spacer(Modifier.width(10.dp))
                Column {
                    Text("CineAI", fontSize = 26.sp, fontWeight = FontWeight.Bold)
                    Text("YOUR AI CINEMATIC STUDIO", color = Color.LightGray, fontSize = 10.sp)
                }
            }

            Text("Create a video from one prompt", fontSize = 21.sp, fontWeight = FontWeight.SemiBold)
            OutlinedTextField(
                value = prompt, onValueChange = { prompt = it },
                modifier = Modifier.fillMaxWidth().height(155.dp),
                placeholder = { Text("Describe your movie idea...") },
                supportingText = { Text("Example: A lost explorer discovers an ancient city in the jungle.") },
                shape = RoundedCornerShape(16.dp)
            )

            Text("VISUAL STYLE", color = Accent, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Cinematic", "Photorealistic", "Anime").forEach {
                    FilterChip(selected = style == it, onClick = { style = it }, label = { Text(it) })
                }
            }

            Text("VIDEO LENGTH", color = Accent, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("30 seconds", "45 seconds", "60 seconds").forEach {
                    FilterChip(selected = length == it, onClick = { length = it }, label = { Text(it) })
                }
            }

            Text("FORMAT", color = Accent, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Vertical 9:16", "Square 1:1", "Wide 16:9").forEach {
                    FilterChip(selected = shape == it, onClick = { shape = it }, label = { Text(it) })
                }
            }

            Button(
                onClick = {
                    if (prompt.isBlank()) {
                        message = "Please enter a video idea first."
                        isPreview = false
                    } else {
                        isPreview = true
                        message = "Your project settings are ready. Connect a video-generation API to render actual AI footage."
                    }
                },
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(14.dp)
            ) { Text("Prepare my video", fontSize = 16.sp) }

            if (isPreview) {
                Card(colors = CardDefaults.cardColors(containerColor = Panel)) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("PROJECT PREVIEW", color = Accent, fontWeight = FontWeight.Bold)
                        Text("Prompt: $prompt")
                        Text("Style: $style  •  Length: $length")
                        Text("Format: $shape")
                    }
                }
            }
            Text(message, color = Color(0xFFB9C0D0), fontSize = 13.sp)
            Text(
                "Prototype note: this build prepares your video brief; it does not yet generate or export AI video. A secure server and video API are needed for real rendering.",
                color = Color(0xFF858C9C), fontSize = 11.sp
            )
            Spacer(Modifier.height(12.dp))
        }
    }
}
