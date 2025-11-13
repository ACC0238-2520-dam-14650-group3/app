package com.example.app_nango.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun OpenChat(navController: NavHostController) {
    Box(modifier = Modifier.fillMaxSize()) {

        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(8.dp)
                .offset(x = (-8).dp, y = 0.dp)
                .background(Color(0xFF5B92AA), shape = RoundedCornerShape(50))
        ) {

            Icon(
                imageVector = Icons.Default.Chat,
                contentDescription = "Open Chat",
                tint = Color.White,
                modifier = Modifier
                    .size(58.dp)
                    .padding(16.dp)
                    .clickable { navController.navigate("chatListScreen") }

            )
        }
    }

}