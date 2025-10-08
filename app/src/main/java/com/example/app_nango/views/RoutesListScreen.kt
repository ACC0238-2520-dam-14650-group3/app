package com.example.app_nango.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.app_nango.components.BottomBarHome
import com.example.app_nango.components.TopBarRoutes
import com.example.app_nango.viewmodel.RoutesViewModel

// ===================================
// 10. ROUTES LIST SCREEN
// ===================================
@Composable
fun RoutesListScreen(navController: NavHostController, routesViewModel: RoutesViewModel) {
    val routes = routesViewModel.routeList

    Scaffold(
        topBar = { TopBarRoutes(navController) },
        bottomBar = { BottomBarHome(navController) },
        containerColor = Color(0xFFF3ECE4)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp)
        ) {
            Text(
                text = "Routes",
                fontSize = 28.sp,
                color = Color(0xFF0F658D),
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)
            )

            LazyColumn {
                items(routes) { route ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(route.startingPoint, fontSize = 18.sp, color = Color(0xFF000000))
                            Text(route.destination, fontSize = 16.sp, color = Color(0xFF0F658D))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Departure Date: ${route.departureDate}")
                            Text("Departure Time: ${route.departureTime}")
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("Group Fare: ${route.groupFare}   Available Seats: ${route.availableSeats}")
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(
                                onClick = { /* TODO: acción futura */ },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38804F)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("View Request", color = Color.White)
                            }
                        }
                    }
                }
            }
        }
    }
}