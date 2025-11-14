package com.example.app_nango.views

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

// ===================================
// NOTIFICATIONS SETTINGS
// ===================================
@Composable
fun Notifications(navController: NavHostController, context: Context) {
    val pref: SharedPreferences? = context.getSharedPreferences("nango_prefs", Context.MODE_PRIVATE)

    // Read saved preferences
    val savedNotificationBadge: Boolean = pref?.getBoolean("notification_badge", true) ?: true
    val savedRoutesNotification: Boolean = pref?.getBoolean("routes_notification", true) ?: true
    val savedRequestNotification: Boolean = pref?.getBoolean("request_notification", false) ?: false
    val savedChatNotification: Boolean = pref?.getBoolean("chat_notification", true) ?: true

    var notificationBadge by remember { mutableStateOf(savedNotificationBadge) }
    var routesNotification by remember { mutableStateOf(savedRoutesNotification) }
    var requestNotification by remember { mutableStateOf(savedRequestNotification) }
    var chatNotification by remember { mutableStateOf(savedChatNotification) }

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
                text = "Notifications",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F658D)
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Notification Badge
        Column {
            Text(
                text = "Notification badge",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF0F658D)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Display a badge with the number of\nunread notifications",
                    fontSize = 14.sp,
                    color = Color(0xFF6B6B6B),
                    modifier = Modifier.weight(1f)
                )
                Switch(
                    checked = notificationBadge,
                    onCheckedChange = {
                        notificationBadge = it
                        val editor: SharedPreferences.Editor = pref!!.edit()
                        editor.putBoolean("notification_badge", it)
                        editor.apply()
                    },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = Color(0xFF38804F),
                        uncheckedThumbColor = Color.White,
                        uncheckedTrackColor = Color(0xFFD0D0D0)
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Push Notifications Section
        Text(
            text = "Push notifications",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF0F658D)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Routes Notification
        NotificationToggleItem(
            label = "Routes",
            checked = routesNotification,
            onCheckedChange = {
                routesNotification = it
                val editor: SharedPreferences.Editor = pref!!.edit()
                editor.putBoolean("routes_notification", it)
                editor.apply()
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Request Notification
        NotificationToggleItem(
            label = "Request",
            checked = requestNotification,
            onCheckedChange = {
                requestNotification = it
                val editor: SharedPreferences.Editor = pref!!.edit()
                editor.putBoolean("request_notification", it)
                editor.apply()
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Chat Notification
        NotificationToggleItem(
            label = "Chat",
            checked = chatNotification,
            onCheckedChange = {
                chatNotification = it
                val editor: SharedPreferences.Editor = pref!!.edit()
                editor.putBoolean("chat_notification", it)
                editor.apply()
            }
        )
    }
}

@Composable
fun NotificationToggleItem(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 15.sp,
            color = Color.Black
        )
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = Color(0xFF38804F),
                uncheckedColor = Color(0xFFD0D0D0),
                checkmarkColor = Color.White
            )
        )
    }
}