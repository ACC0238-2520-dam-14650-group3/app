package com.example.app_nango.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.app_nango.R

data class Message(
    val id: Int,
    val text: String,
    val isFromUser: Boolean // true si el mensaje es del conductor, false si es del pasajero
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    navController: NavHostController,
    passengerName: String = "Laura Pérez",
    profileImage: Int = R.drawable.user1
) {
    val messages = remember {
        mutableStateListOf(
            Message(1, "Hey! Are you close?", false),
            Message(2, "Yes, I’ll be there in 5 minutes 🚗", true),
            Message(3, "Perfect, I’ll wait by the main gate.", false),
            Message(4, "Got it! See you soon.", true)
        )
    }

    var messageText by remember { mutableStateOf(TextFieldValue("")) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3ECE4))
    ) {

        // Top bar
        TopAppBar(
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = profileImage),
                        contentDescription = passengerName,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .border(2.dp, Color(0xFF5B92AA), CircleShape)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(passengerName, color = Color.White)
                    Spacer(modifier = Modifier.weight(1f))
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "More",
                        tint = Color.White
                    )

                }
            },
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color(0xFF5B92AA)
            )
        )

        // Lista de mensajes
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            reverseLayout = true
        ) {
            items(messages.reversed()) { message ->
                ChatBubble(message)
            }
        }

        // Input de mensaje
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(8.dp)
                .navigationBarsPadding(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = messageText,
                onValueChange = { messageText = it },
                modifier = Modifier
                    .weight(1f)
                    .height(70.dp),
                placeholder = { Text("Write a message...") },
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color(0xFFF8F8F8),
                    focusedContainerColor = Color(0xFFF8F8F8),
                    focusedPlaceholderColor = Color(0xFF5B92AA),
                    unfocusedPlaceholderColor = Color(0xFF8EAAB5),
                    cursorColor = Color(0xFF0F658D),
                    focusedTextColor = Color(0xFF0F658D),
                    unfocusedTextColor = Color(0xFF0F658D),
                    // Color del indicador (la línea de abajo)
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,

                    ),
                shape = RoundedCornerShape(20.dp)
            )

            IconButton(
                onClick = {
                    if (messageText.text.isNotBlank()) {
                        messages.add(Message(messages.size + 1, messageText.text, true))
                        messageText = TextFieldValue("")
                    }
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Send,
                    contentDescription = "Send",
                    tint = Color(0xFF5B92AA)
                )
            }
        }
    }
}

@Composable
fun ChatBubble(message: Message) {
    val bubbleColor = if (message.isFromUser) Color(0xFFD8F3DC) else Color.White

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = if (message.isFromUser) Arrangement.End else Arrangement.Start
    ) {
        Box(
            modifier = Modifier
                .background(bubbleColor, RoundedCornerShape(16.dp))
                .padding(horizontal = 14.dp, vertical = 10.dp)
                .widthIn(max = 260.dp)
        ) {
            Text(text = message.text, color = Color.Black)
        }
    }
}
