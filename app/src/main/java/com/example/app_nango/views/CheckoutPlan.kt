package com.example.app_nango.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.app_nango.components.TopBarPlans

@Composable
fun CheckoutPlan(
    navController: NavHostController,
    title: String,
    price: String,
    frequency: String
) {
    val features = when (title) {
        "Basic" -> listOf(
            "Basic plan of Ñango",
            "Create routes and requests",
            "Customize your profile"
        )
        "National Future" -> listOf(
            "Basic debt management tools",
            "Income and expenses tracking",
            "Budget creation tools",
            "Access to standard financial education materials"
        )
        "Pro Generation" -> listOf(
            "All Pro Generation features",
            "Personalized financial consulting",
            "Priority customer support"
        )
        else -> emptyList()
    }

    var name by remember { mutableStateOf("") }
    var cardNumber by remember { mutableStateOf("") }
    var expireDate by remember { mutableStateOf("") }
    var securityCode by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3ECE4))
    ) {
        TopBarPlans(navController)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // === Título ===
            Text(
                text = "Checkout Plan",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F658D),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // === Card del plan elegido ===
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(4.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth()
                ) {
                    // Header con título y precio
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = title,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 18.sp,
                            color = Color(0xFF38804F)
                        )
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = price,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF38804F)
                            )
                            Text(
                                text = "/$frequency",
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                        }
                    }

                    Divider(
                        color = Color(0xFFE0E0E0),
                        thickness = 1.dp,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )

                    // Lista de features
                    for (feature in features) {
                        Text(
                            text = "• $feature",
                            fontSize = 14.sp,
                            color = Color.DarkGray,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                }
            }

            // === FORMULARIO DE PAGO ===
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Card Owner Name") },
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
                placeholder = { Text("Enter Your Name") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = cardNumber,
                onValueChange = { cardNumber = it },
                label = { Text("Card Number") },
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
                placeholder = { Text("1234 5678 9012 3456") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = expireDate,
                    onValueChange = { expireDate = it },
                    label = { Text("Expire Date") },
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
                    placeholder = { Text("MM/YY") },
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = securityCode,
                    onValueChange = { securityCode = it },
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
                    label = { Text("Security Code") },
                    placeholder = { Text("123") },
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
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
                placeholder = { Text("example@mail.com") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(24.dp))
            Button(
                onClick = {
                    // Acción al pagar (aquí redirigir a otra pantalla)
                    navController.navigate("home")
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38804F)),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text("Pay", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
            }
        }
    }
}
