package com.example.app_nango.views

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app_nango.R
import com.example.app_nango.components.BottomBarHome
import com.example.app_nango.components.TopBarPlans
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import java.text.Normalizer

data class ChatPreview(
    val id: Int,
    val passengerName: String,
    val lastMessage: String,
    val lastMessageDate: String,
    val status: String,
    val profileImage: Int
)

@Composable
fun ChatListScreen(navController: NavHostController) {

    // Datos mockeados
    val mockChats = listOf(
        ChatPreview(
            id = 1,
            passengerName = "Laura Pérez",
            lastMessage = "Thanks for the ride! 🚗",
            lastMessageDate = "Nov 12, 2025",
            status = "Completed",
            profileImage = R.drawable.user1
        ),
        ChatPreview(
            id = 2,
            passengerName = "Andrés García",
            lastMessage = "What time do we meet tomorrow?",
            lastMessageDate = "Nov 11, 2025",
            status = "Confirmed",
            profileImage = R.drawable.user2
        ),
        ChatPreview(
            id = 3,
            passengerName = "María López",
            lastMessage = "Okay, maybe next time!",
            lastMessageDate = "Nov 10, 2025",
            status = "Rejected",
            profileImage = R.drawable.user3
        )
    )

    // Helper para normalizar: quitar acentos y pasar a minúsculas
    fun normalize(input: String): String {
        val normalized = Normalizer.normalize(input, Normalizer.Form.NFD)
        // quitar marcas diacríticas (acentos)
        return normalized.replace("\\p{M}+".toRegex(), "").lowercase().trim()
    }

    var searchQuery by remember { mutableStateOf("") }
    val filteredChats = remember(searchQuery) {
        val q = normalize(searchQuery)
        if (q.isBlank()) mockChats
        else mockChats.filter {
            normalize(it.passengerName).contains(q)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3ECE4))
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        TopBarPlans(navController)

        Spacer(modifier = Modifier.height(18.dp))
        Text(
            text = "Chats",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0F658D),
            modifier = Modifier.padding(vertical = 8.dp)
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Search chats", color = Color(0xFF5B92AA)) },
            singleLine = true,
            shape = RoundedCornerShape(20.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color(0xFF0F658D),
                unfocusedTextColor = Color(0xFF0F658D),
                focusedBorderColor = Color(0xFF5B92AA),
                unfocusedBorderColor = Color.LightGray,
                focusedPlaceholderColor = Color(0xFF5B92AA),
                unfocusedPlaceholderColor = Color(0xFF8EAAB5),
                cursorColor = Color(0xFF0F658D)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (filteredChats.isEmpty()) {
            Text(
                text = "No chats found",
                fontSize = 16.sp,
                color = Color(0xFF0F658D),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 16.dp)
            )
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                filteredChats.forEach { chat ->
                    ChatCard(chat, navController)
                }
            }
        }
    }
}

@Composable
fun ChatCard(chat: ChatPreview, navController: NavHostController) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(90.dp)
            .clickable {
                val encodedName = URLEncoder.encode(chat.passengerName, StandardCharsets.UTF_8.toString())
                val route = "chatScreen/$encodedName/${chat.profileImage}"
                navController.navigate(route)
            }
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(55.dp)
                    .border(width = 1.dp, color = Color(0xFF5B92AA), shape = CircleShape)
                    .clip(CircleShape)
                    .background(Color.LightGray, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = chat.profileImage),
                    contentDescription = chat.passengerName,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(52.dp)
                        .background(Color.Gray, CircleShape)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = chat.passengerName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = chat.lastMessage,
                    fontSize = 14.sp,
                    color = Color.Gray,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxHeight()
            ) {
                Text(
                    text = chat.status,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = when (chat.status) {
                        "Completed" -> Color(0xFF38804F)
                        "Confirmed" -> Color(0xFF5B92AA)
                        "Rejected" -> Color(0xFFD32F2F)
                        "Canceled" -> Color(0xFF757575)
                        else -> Color.Gray
                    }
                )
                Text(
                    text = chat.lastMessageDate,
                    fontSize = 11.sp,
                    color = Color.Gray
                )
            }
        }
    }
}
