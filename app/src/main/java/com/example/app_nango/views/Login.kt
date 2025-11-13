package com.example.app_nango.views

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavHostController


// ===================================
// 3. LOGIN (actualizado)
// ===================================
@Composable
fun Login(navController: NavHostController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var remember by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3ECE4))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Text(
            text = "Sign in",
            fontSize = 28.sp,
            color = Color(0xFF0F658D),
            fontWeight = FontWeight.Bold
        )

        Column(modifier = Modifier.fillMaxWidth()) {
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

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = remember, onCheckedChange = { remember = it })
                Text("Remember me", color = Color(0xFF6B6B6B))
            }
            Text(
                text = "Forgot password?",
                color = Color(0xFF5B92AA),
                modifier = Modifier.clickable { showResetDialog = true }
            )
        }

        Button(
            onClick = { navController.navigate("profileVerification") },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38804F)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Next", color = Color.White)
        }

        Text(
            text = "Are you new? Register",
            modifier = Modifier.clickable { navController.navigate("registro") },
            color = Color(0xFF38804F)
        )
    }
    if (showResetDialog) {
        Dialog(onDismissRequest = { showResetDialog = false }) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, shape = RoundedCornerShape(16.dp))
                    .padding(24.dp)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "Reset password",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF000000)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        "We sent an email to your account.\nClick the link to reset your password.",
                        textAlign = TextAlign.Center,
                        color = Color(0xFF6B6B6B),
                        fontSize = 16.sp
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = { showResetDialog = false },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38804F)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Confirm", color = Color.White)
                    }
                }
            }
        }
    }
}
