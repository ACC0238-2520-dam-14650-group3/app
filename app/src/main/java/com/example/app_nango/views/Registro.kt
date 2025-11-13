package com.example.app_nango.views

import android.content.Context
import androidx.compose.material3.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

//IMPORTAR MANUAL
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
//
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.app_nango.modelo.beans.Post
import com.example.app_nango.viewmodel.PostViewModel

// ===================================
// 2. REGISTRO (actualizado)
// ===================================
@Composable
fun Registro(navController: NavHostController) {
    var name by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var profile by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3ECE4))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Text(
            text = "Registration",
            fontSize = 28.sp,
            color = Color(0xFF0F658D),
            fontWeight = FontWeight.Bold
        )

        Column(modifier = Modifier.fillMaxWidth()) {
            Text("Name", color = Color(0xFF0F658D), fontWeight = FontWeight.SemiBold)
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Enter your name") },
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
                    .padding(top = 4.dp, bottom = 12.dp)
            )

            Text("Last Name", color = Color(0xFF0F658D), fontWeight = FontWeight.SemiBold)
            OutlinedTextField(
                value = lastName,
                onValueChange = { lastName = it },
                label = { Text("Enter your last name") },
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
                    .padding(top = 4.dp, bottom = 12.dp)
            )

            Text("Email", color = Color(0xFF0F658D), fontWeight = FontWeight.SemiBold)
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Enter your email") },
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
                    .padding(top = 4.dp, bottom = 12.dp)
            )

            Text("Password", color = Color(0xFF0F658D), fontWeight = FontWeight.SemiBold)
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Enter your password") },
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
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp, bottom = 12.dp)
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                "Select your profile",
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF0F658D)
            )
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp)
            ) {
                Button(
                    onClick = { profile = "Driver" },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (profile == "Driver") Color(0xFF38804F) else Color.LightGray
                    )
                ) { Text("Driver", color = Color.White) }

                Button(
                    onClick = { profile = "Passenger" },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (profile == "Passenger") Color(0xFF38804F) else Color.LightGray
                    )
                ) { Text("Passenger", color = Color.White) }
            }
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Button(
                onClick = { navController.navigate("login") },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38804F)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Next", color = Color.White)
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Do you already have account? Sign in",
                modifier = Modifier.clickable { navController.navigate("login") },
                color = Color(0xFF38804F)
            )
        }
    }
}