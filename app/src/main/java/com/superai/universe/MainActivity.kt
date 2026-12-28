
package com.superai.universe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val AppBackground = Color(0xFF0B1020)
private val PanelColor = Color(0xFF18233B)
private val AccentColor = Color(0xFF8B7CFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SuperAIApp()
        }
    }
}

@Composable
fun SuperAIApp() {
    var selectedTab by remember { mutableStateOf("Home") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = AccentColor,
            background = AppBackground,
            surface = PanelColor
        )
    ) {
        Scaffold(
            containerColor = AppBackground,
            bottomBar = {
                NavigationBar(
                    containerColor = PanelColor
                ) {
                    val tabs = listOf(
                        Triple("Home", Icons.Default.Home, "Home"),
                        Triple("Chat", Icons.Default.Chat, "Chat"),
                        Triple("Live", Icons.Default.Mic, "Live"),
                        Triple("Create", Icons.Default.AutoAwesome, "Create"),
                        Triple("Profile", Icons.Default.Person, "Profile")
                    )

                    tabs.forEach { (label, icon, route) ->
                        NavigationBarItem(
                            selected = selectedTab == route,
                            onClick = { selectedTab = route },
                            icon = {
                                Icon(icon, contentDescription = label)
                            },
                            label = { Text(label) }
                        )
                    }
                }
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                when (selectedTab) {
                    "Home" -> HomeScreen(
                        onChat = { selectedTab = "Chat" },
                        onCreate = { selectedTab = "Create" },
                        onLive = { selectedTab = "Live" }
                    )
                    "Chat" -> ChatScreen()
                    "Live" -> LiveScreen()
                    "Create" -> CreateScreen()
                    "Profile" -> ProfileScreen()
                }
            }
        }
    }
}

@Composable
fun HomeScreen(
    onChat: () -> Unit,
    onCreate: () -> Unit,
    onLive: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                "SUPER AI UNIVERSE",
                color = Color.White,
                fontSize = 25.sp
            )
            Text(
                "One Universe. All AI Power.",
                color = Color.LightGray
            )
        }

        item {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = PanelColor
                ),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(
                    Modifier.padding(20.dp)
                ) {
                    Text(
                        "Your AI Universe",
                        color = Color.White,
                        fontSize = 22.sp
                    )
                    Text(
                        "Chat, create, research and explore.",
                        color = Color.LightGray
                    )
                    Spacer(Modifier.height(16.dp))
                    Button(
                        onClick = onChat,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.Chat, null)
                        Spacer(Modifier.width(8.dp))
                        Text("Start AI Chat")
                    }
                }
            }
        }

        item {
            Text(
                "AI Models",
                color = Color.White,
                fontSize = 20.sp
            )
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf(
                    "ChatGPT" to "OpenAI",
                    "Gemini" to "Google",
                    "Claude" to "Anthropic",
                    "DeepSeek" to "DeepSeek",
                    "Grok" to "xAI",
                    "Perplexity" to "Perplexity"
                ).forEach { (name, company) ->
                    FeatureRow(name, company)
                }
            }
        }

        item {
            Text(
                "Explore Features",
                color = Color.White,
                fontSize = 20.sp
            )
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                FeatureButton("Live Voice Assistant", onLive)
                FeatureButton("Image & Video Studio", onCreate)
                FeatureButton("AI Research & Documents", onChat)
                FeatureButton("AI Coding Assistant", onChat)
            }
        }
    }
}

@Composable
fun FeatureRow(name: String, company: String) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = PanelColor
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.AutoAwesome,
                contentDescription = null,
                tint = AccentColor
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(name, color = Color.White)
                Text(
                    company,
                    color = Color.LightGray,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun FeatureButton(title: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = PanelColor
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.AutoAwesome,
                null,
                tint = AccentColor
            )
            Spacer(Modifier.width(12.dp))
            Text(title, color = Color.White)
            Spacer(Modifier.weight(1f))
            Icon(
                Icons.Default.ArrowForward,
                null,
                tint = Color.LightGray
            )
        }
    }
}

@Composable
fun ChatScreen() {
    var message by remember { mutableStateOf("") }
    var model by remember { mutableStateOf("Auto AI") }
    var expanded by remember { mutableStateOf(false) }
    val messages = remember { mutableStateListOf<String>() }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "AI Conversation",
            color = Color.White,
            fontSize = 23.sp
        )

        Box {
            OutlinedButton(onClick = { expanded = true }) {
                Text(model)
                Icon(Icons.Default.ArrowDropDown, null)
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                listOf(
                    "Auto AI", "ChatGPT", "Gemini",
                    "Claude", "DeepSeek", "Grok", "Perplexity"
                ).forEach {
                    DropdownMenuItem(
                        text = { Text(it) },
                        onClick = {
                            model = it
                            expanded = false
                        }
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(messages) {
                Text(
                    it,
                    color = Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            PanelColor,
                            RoundedCornerShape(14.dp)
                        )
                        .padding(14.dp)
                )
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { }) {
                Icon(
                    Icons.Default.AttachFile,
                    null,
                    tint = Color.White
                )
            }

            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Ask anything...") },
                maxLines = 4
            )

            IconButton(onClick = { }) {
                Icon(
                    Icons.Default.Mic,
                    null,
                    tint = AccentColor
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = {
                if (message.isNotBlank()) {
                    messages.add("You: $message")
                    messages.add(
                        "SUPER AI: API connection will be added in the next phase."
                    )
                    message = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Send, null)
            Spacer(Modifier.width(8.dp))
            Text("Send Message")
        }
    }
}

@Composable
fun LiveScreen() {
    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            Icons.Default.GraphicEq,
            null,
            tint = AccentColor,
            modifier = Modifier.size(90.dp)
        )
        Text(
            "SUPER AI LIVE",
            color = Color.White,
            fontSize = 26.sp
        )
        Text(
            "Live voice connection will be integrated.",
            color = Color.LightGray
        )
        Spacer(Modifier.height(24.dp))
        Button(onClick = { }) {
            Icon(Icons.Default.Mic, null)
            Spacer(Modifier.width(8.dp))
            Text("Start Voice")
        }
    }
}

@Composable
fun CreateScreen() {
    Column(
        Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            "AI Creative Studio",
            color = Color.White,
            fontSize = 24.sp
        )
        FeatureRow("AI Image Generator", "Image API connection pending")
        FeatureRow("AI Video Generator", "Video API connection pending")
        FeatureRow("Photo Understanding", "Vision API connection pending")
        FeatureRow("Document Assistant", "PDF support pending")
    }
}

@Composable
fun ProfileScreen() {
    Column(
        Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            "Profile & Settings",
            color = Color.White,
            fontSize = 24.sp
        )
        FeatureRow("Login / Signup", "Account system pending")
        FeatureRow("AI API Settings", "Secure backend configuration")
        FeatureRow("Voice Settings", "Language and speech")
        FeatureRow("Appearance", "Theme settings")
        FeatureRow("Privacy & Security", "Permissions and data")
        FeatureRow("Chat History", "Conversation storage")
        FeatureRow("Phone Assistant", "User-approved phone actions")
    }
}
