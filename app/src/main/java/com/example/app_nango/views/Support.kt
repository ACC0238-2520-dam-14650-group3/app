package com.example.app_nango.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

// ===================================
// SUPPORT
// ===================================
@Composable
fun Support(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3ECE4))
            .padding(20.dp)
            .padding(top = 30.dp)
    ) {
        // Top bar with back button and title
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            IconButton(
                onClick = { navController.navigateUp() },
                modifier = Modifier.align(Alignment.CenterStart)
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color(0xFF0F658D)
                )
            }

            Text(
                text = "Support",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F658D)
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Support Options
        SupportOptionCard(
            icon = Icons.Default.Warning,
            title = "Issues with the app",
            description = "Is something not working properly? Report it\nhere so we can help you quickly.",
            onClick = { /* Handle issues click */ }
        )

        Spacer(modifier = Modifier.height(16.dp))

        SupportOptionCard(
            icon = Icons.Default.Build,
            title = "Technical support",
            description = "Do you have questions about how to use\nNanGo? Access our FAQs or chat with\nsupport agent.",
            onClick = { /* Handle technical support click */ }
        )

        Spacer(modifier = Modifier.height(16.dp))

        SupportOptionCard(
            icon = Icons.Default.Phone,
            title = "Hotline",
            description = "If you need urgent help, call out support\nnumber directly.",
            onClick = { /* Handle hotline click */ }
        )

        Spacer(modifier = Modifier.height(16.dp))

        SupportOptionCard(
            icon = Icons.Default.Email,
            title = "Contact us by email",
            description = "You can also send us your questions or\nsuggestion via email.",
            onClick = { /* Handle email click */ }
        )
    }
}

@Composable
fun SupportOptionCard(
    icon: ImageVector,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color(0xFF0F658D),
                modifier = Modifier.size(32.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Text Content
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    fontSize = 13.sp,
                    color = Color(0xFF6B6B6B)
                )
            }

            // Arrow Icon
            Icon(
                imageVector = Icons.Default.ArrowForward,
                contentDescription = "Go",
                tint = Color(0xFF0F658D),
                modifier = Modifier.size(24.dp)
            )
        }
    }
}