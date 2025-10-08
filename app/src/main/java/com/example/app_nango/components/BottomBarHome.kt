package com.example.app_nango.components


import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavHostController
// ===================================
// 7.2 BOTTOM BAR HOME
// ===================================
@Composable
fun BottomBarHome(navController: NavHostController) {
    NavigationBar(containerColor = Color(0xFFF3ECE4)) {
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("home") },
            icon = {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "Home",
                    tint = Color(0xFF0F658D)
                )
            },
            label = { Text("Home") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("routesForm") },
            icon = {
                Icon(
                    imageVector = Icons.Default.Place, // 🔹 Gota invertida (añadir recurso)
                    contentDescription = "Routes",
                    tint = Color(0xFF0F658D)
                )
            },
            label = { Text("Routes") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("requests") },
            icon = {
                Icon(
                    imageVector = Icons.Default.DateRange, // 🔹 Tabla de apuntes
                    contentDescription = "Requests",
                    tint = Color(0xFF0F658D)
                )
            },
            label = { Text("Requests") }
        )
        NavigationBarItem(
            selected = false,
            onClick = { navController.navigate("history") },
            icon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "History",
                    tint = Color(0xFF0F658D)
                )
            },
            label = { Text("History") }
        )
    }
}