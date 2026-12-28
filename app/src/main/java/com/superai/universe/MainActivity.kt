
package com.superai.universe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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
    var message by remember { mutableStateOf("") }
    var selectedModel by remember { mutableStateOf("Auto AI") }
    val messages = remember {
        mutableStateListOf<String>()
    }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF101426)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text(
                    "SUPER AI UNIVERSE",
                    color = Color.White,
                    fontSize = 25.sp
                )

                Text(
                    "Your All-in-One AI Assistant",
                    color = Color(0xFF9BA8C8),
                    fontSize = 13.sp
                )

                Spacer(Modifier.height(20.dp))

                Text(
                    "Choose AI Model",
                    color = Color.White
                )

                Spacer(Modifier.height(8.dp))

                var expanded by remember {
                    mutableStateOf(false)
                }

                Box {
                    Button(
                        onClick = { expanded = true }
                    ) {
                        Text(selectedModel)
                    }

                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = {
                            expanded = false
                        }
                    ) {
                        listOf(
                            "Auto AI",
                            "ChatGPT",
                            "Gemini",
                            "Claude",
                            "DeepSeek"
                        ).forEach { model ->
                            DropdownMenuItem(
                                text = { Text(model) },
                                onClick = {
                                    selectedModel = model
                                    expanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))

                Text(
                    "How can I help you?",
                    color = Color.White,
                    fontSize = 20.sp
                )

                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement =
                        Arrangement.spacedBy(10.dp)
                ) {
                    items(messages) { item ->
                        Text(
                            item,
                            color = Color.White,
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Color(0xFF222D49),
                                    RoundedCornerShape(12.dp)
                                )
                                .padding(14.dp)
                        )
                    }
                }

                OutlinedTextField(
                    value = message,
                    onValueChange = {
                        message = it
                    },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("Ask anything...")
                    },
                    maxLines = 4
                )

                Spacer(Modifier.height(8.dp))

                Button(
                    onClick = {
                        if (message.isNotBlank()) {
                            messages.add("You: $message")
                            messages.add(
                                "SUPER AI: AI connection will be added next."
                            )
                            message = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Send Message")
                }
            }
        }
    }
}
