package com.example.app_nango.components


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.material.icons.Icons
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavHostController

// ===================================
// 7.2 BOTTOM BAR HOME
// ===================================

@Composable
fun BottomBarHome(navController: NavHostController) {

    val currentRoute = navController.currentBackStackEntry?.destination?.route

    Column {
        Divider(color = Color.LightGray, thickness = 1.dp)

        NavigationBar(
            containerColor = Color(0xFFF3ECE4),
            tonalElevation = 0.dp
        ) {
            BottomBarItem(
                icon = Icons.Default.Home,
                label = "Home",
                isSelected = currentRoute == "home",
                onClick = { navController.navigate("home") }
            )

            BottomBarItem(
                icon = Icons.Default.Place,
                label = "Routes",
                isSelected = currentRoute == "routesForm",
                onClick = { navController.navigate("routesForm") }
            )

            BottomBarItem(
                icon = Icons.Default.DateRange,
                label = "Requests",
                isSelected = currentRoute == "requests",
                onClick = { navController.navigate("requests") }
            )

            BottomBarItem(
                icon = Icons.Default.Search,
                label = "History",
                isSelected = currentRoute == "historyScreen",
                onClick = { navController.navigate("historyScreen") }
            )
        }
    }
}

@Composable
fun RowScope.BottomBarItem(
    icon: ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    NavigationBarItem(
        selected = false,
        onClick = onClick,
        icon = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (isSelected) {
                    Box(
                        modifier = Modifier
                            .height(3.dp)
                            .width(24.dp)
                            .background(Color(0xFF38804F))
                    )
                } else {
                    Spacer(modifier = Modifier.height(3.dp))
                }

                Spacer(modifier = Modifier.height(10.dp))

                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = Color(0xFF0F658D)
                )
            }
        },
        label = { Text(label) }
    )
}