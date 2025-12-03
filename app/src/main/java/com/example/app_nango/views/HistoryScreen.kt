package com.example.app_nango.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.app_nango.components.BottomBarHome
import com.example.app_nango.components.OpenChat
import com.example.app_nango.components.TopBarHome
import com.example.app_nango.components.OpenCommentsButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(navController: NavHostController) {
    var expanded by remember { mutableStateOf(false) }
    var selectedMonth by remember { mutableStateOf("All") }
    val months = listOf(
        "All", "January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December"
    )
    var tripCost by remember { mutableStateOf(TextFieldValue("")) }

    Scaffold(
        topBar = { TopBarHome(navController) },
        bottomBar = { BottomBarHome(navController) },
        floatingActionButton = {
            OpenChat(navController)
        },
        floatingActionButtonPosition = FabPosition.End,
        containerColor = Color(0xFFF3ECE4)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "History",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .padding(vertical = 32.dp)
                        .fillMaxWidth()
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 24.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Dropdown Month
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 20.dp)
                    ) {
                        OutlinedTextField(
                            value = selectedMonth,
                            onValueChange = {},
                            label = { Text("Month", color = Color(0xFF38804F)) },
                            readOnly = true,
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color(0xFFF8F8F8),
                                unfocusedContainerColor = Color(0xFFF8F8F8),
                                focusedTextColor = Color(0xFF0F658D),
                                unfocusedTextColor = Color(0xFF0F658D),
                                cursorColor = Color(0xFF0F658D)
                            )
                        )
                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false },
                            modifier = Modifier.background(Color(0xFFF8F8F8))
                        ) {
                            months.forEach { month ->
                                DropdownMenuItem(
                                    text = { Text(month, color = Color(0xFF0F658D)) },
                                    onClick = {
                                        selectedMonth = month
                                        expanded = false
                                    }
                                )
                            }
                        }
                        Box(
                            Modifier
                                .matchParentSize()
                                .padding(end = 40.dp)
                                .clickable { expanded = true }) {}
                    }

                    // Trip cost input
                    OutlinedTextField(
                        value = tripCost,
                        onValueChange = { tripCost = it },
                        label = { Text("Trip cost", color = Color(0xFF38804F)) },
                        colors = TextFieldDefaults.colors(
                            unfocusedContainerColor = Color(0xFFF8F8F8),
                            focusedContainerColor = Color(0xFFF8F8F8),
                            cursorColor = Color(0xFF0F658D),
                            focusedTextColor = Color(0xFF0F658D),
                            unfocusedTextColor = Color(0xFF0F658D)
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 20.dp),
                        singleLine = true
                    )
                }
            }

            // Botón Generate
            Button(
                onClick = { /* TODO: lógica luego */ },
                modifier = Modifier
                    .fillMaxWidth(0.5f)
                    .height(70.dp)
                    .padding(bottom = 32.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38804F))
            ) {
                Text("Generate", fontSize = 18.sp, color = Color.White)
            }
        }
    }
}