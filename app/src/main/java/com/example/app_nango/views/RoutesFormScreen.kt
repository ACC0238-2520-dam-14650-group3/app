package com.example.app_nango.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.app_nango.components.BottomBarHome
import com.example.app_nango.components.TopBarRoutes
import com.example.app_nango.modelo.beans.RouteData
import com.example.app_nango.viewmodel.RoutesViewModel

@Composable
fun RoutesFormScreen(navController: NavHostController, routesViewModel: RoutesViewModel) {
    var id by remember { mutableStateOf(0) }
    var startingPoint by remember { mutableStateOf("") }
    var destination by remember { mutableStateOf("") }
    var departureDate by remember { mutableStateOf("") }
    var departureTime by remember { mutableStateOf("") }
    var groupFare by remember { mutableStateOf("") }
    var availableSeats by remember { mutableStateOf("") }

    Scaffold(
        topBar = { TopBarRoutes(navController) },
        bottomBar = { BottomBarHome(navController) },
        containerColor = Color(0xFFF3ECE4)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .background(Color(0xFFF3ECE4))
                .padding(horizontal = 24.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Título
            Text(
                text = "Routes",
                fontSize = 28.sp,
                color = Color(0xFF0F658D),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            // Campos
            Column(modifier = Modifier.fillMaxWidth()) {

                Text("Starting Point", color = Color(0xFF0F658D), fontWeight = FontWeight.SemiBold)
                OutlinedTextField(
                    value = startingPoint,
                    onValueChange = { startingPoint = it },
                    label = { Text("Enter your starting point") },
                    colors = TextFieldDefaults.colors (
                        focusedTextColor = Color.Black,              // texto escrito
                        unfocusedTextColor = Color.Black,
                        focusedLabelColor = Color(0xFF0F658D),       // label (Enter your name)
                        unfocusedLabelColor = Color(0xFF0F658D),
                        focusedContainerColor = Color(0xFFF3ECE4),         // fondo blanco al enfocar
                        unfocusedContainerColor = Color(0xFFF3ECE4),       // fondo blanco normal
                        cursorColor = Color(0xFF0F658D),             // color del cursor
                        focusedIndicatorColor = Color(0xFF0F658D),   // borde azul al enfocar
                        unfocusedIndicatorColor = Color(0xFFB0BEC5)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp, bottom = 10.dp)
                )

                Text("Destination", color = Color(0xFF0F658D), fontWeight = FontWeight.SemiBold)
                OutlinedTextField(
                    value = destination,
                    onValueChange = { destination = it },
                    label = { Text("Enter your destination") },
                    colors = TextFieldDefaults.colors (
                        focusedTextColor = Color.Black,              // texto escrito
                        unfocusedTextColor = Color.Black,
                        focusedLabelColor = Color(0xFF0F658D),       // label (Enter your name)
                        unfocusedLabelColor = Color(0xFF0F658D),
                        focusedContainerColor = Color(0xFFF3ECE4),         // fondo blanco al enfocar
                        unfocusedContainerColor = Color(0xFFF3ECE4),       // fondo blanco normal
                        cursorColor = Color(0xFF0F658D),             // color del cursor
                        focusedIndicatorColor = Color(0xFF0F658D),   // borde azul al enfocar
                        unfocusedIndicatorColor = Color(0xFFB0BEC5)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp, bottom = 10.dp)
                )

                Text("Departure Date", color = Color(0xFF0F658D), fontWeight = FontWeight.SemiBold)
                OutlinedTextField(
                    value = departureDate,
                    onValueChange = { departureDate = it },
                    label = { Text("Enter date (e.g. 24/05)") },
                    colors = TextFieldDefaults.colors (
                        focusedTextColor = Color.Black,              // texto escrito
                        unfocusedTextColor = Color.Black,
                        focusedLabelColor = Color(0xFF0F658D),       // label (Enter your name)
                        unfocusedLabelColor = Color(0xFF0F658D),
                        focusedContainerColor = Color(0xFFF3ECE4),         // fondo blanco al enfocar
                        unfocusedContainerColor = Color(0xFFF3ECE4),       // fondo blanco normal
                        cursorColor = Color(0xFF0F658D),             // color del cursor
                        focusedIndicatorColor = Color(0xFF0F658D),   // borde azul al enfocar
                        unfocusedIndicatorColor = Color(0xFFB0BEC5)
                    ),
                    leadingIcon = { Icon(Icons.Default.DateRange, contentDescription = null) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp, bottom = 10.dp)
                )

                Text("Departure Time", color = Color(0xFF0F658D), fontWeight = FontWeight.SemiBold)
                OutlinedTextField(
                    value = departureTime,
                    onValueChange = { departureTime = it },
                    label = { Text("Enter time (e.g. 13:30)") },
                    colors = TextFieldDefaults.colors (
                        focusedTextColor = Color.Black,              // texto escrito
                        unfocusedTextColor = Color.Black,
                        focusedLabelColor = Color(0xFF0F658D),       // label (Enter your name)
                        unfocusedLabelColor = Color(0xFF0F658D),
                        focusedContainerColor = Color(0xFFF3ECE4),         // fondo blanco al enfocar
                        unfocusedContainerColor = Color(0xFFF3ECE4),       // fondo blanco normal
                        cursorColor = Color(0xFF0F658D),             // color del cursor
                        focusedIndicatorColor = Color(0xFF0F658D),   // borde azul al enfocar
                        unfocusedIndicatorColor = Color(0xFFB0BEC5)
                    ),
                    leadingIcon = { Icon(Icons.Default.DateRange, contentDescription = null) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp, bottom = 10.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f).padding(end = 6.dp)) {
                        Text("Group Fare", color = Color(0xFF0F658D), fontWeight = FontWeight.SemiBold)
                        OutlinedTextField(
                            value = groupFare,
                            onValueChange = { groupFare = it },
                            colors = TextFieldDefaults.colors (
                                focusedTextColor = Color.Black,              // texto escrito
                                unfocusedTextColor = Color.Black,
                                focusedLabelColor = Color(0xFF0F658D),       // label (Enter your name)
                                unfocusedLabelColor = Color(0xFF0F658D),
                                focusedContainerColor = Color(0xFFF3ECE4),         // fondo blanco al enfocar
                                unfocusedContainerColor = Color(0xFFF3ECE4),       // fondo blanco normal
                                cursorColor = Color(0xFF0F658D),             // color del cursor
                                focusedIndicatorColor = Color(0xFF0F658D),   // borde azul al enfocar
                                unfocusedIndicatorColor = Color(0xFFB0BEC5)
                            ),
                            label = { Text("Enter fare (e.g. S/. 20)") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 4.dp)
                        )
                    }

                    Column(modifier = Modifier.weight(1f).padding(start = 6.dp)) {
                        Text("Available Seats", color = Color(0xFF0F658D), fontWeight = FontWeight.SemiBold)
                        OutlinedTextField(
                            value = availableSeats,
                            onValueChange = { availableSeats = it },
                            colors = TextFieldDefaults.colors (
                                focusedTextColor = Color.Black,              // texto escrito
                                unfocusedTextColor = Color.Black,
                                focusedLabelColor = Color(0xFF0F658D),       // label (Enter your name)
                                unfocusedLabelColor = Color(0xFF0F658D),
                                focusedContainerColor = Color(0xFFF3ECE4),         // fondo blanco al enfocar
                                unfocusedContainerColor = Color(0xFFF3ECE4),       // fondo blanco normal
                                cursorColor = Color(0xFF0F658D),             // color del cursor
                                focusedIndicatorColor = Color(0xFF0F658D),   // borde azul al enfocar
                                unfocusedIndicatorColor = Color(0xFFB0BEC5)
                            ),
                            label = { Text("Enter number of seats") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 🔹 Fila con ambos botones
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Botón "Generate"
                Button(
                    onClick = {
                        val route = RouteData(
                            id,
                            startingPoint,
                            destination,
                            departureDate,
                            departureTime,
                            groupFare,
                            availableSeats
                        )
                        routesViewModel.addRoute(route)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38804F)),
                    modifier = Modifier
                        .weight(1f)
                        .height(55.dp)
                ) {
                    Text("Generate", color = Color.White, fontSize = 16.sp)
                }

                // Botón "View Routes"
                Button(
                    onClick = { navController.navigate("routesList") },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38804F)),
                    modifier = Modifier
                        .weight(1f)
                        .height(55.dp)
                ) {
                    Text("View Routes", color = Color.White, fontSize = 16.sp)
                }
            }

            Spacer(modifier = Modifier.height(12.dp)) // margen inferior para que no quede pegado a la bottom bar
        }
    }
}