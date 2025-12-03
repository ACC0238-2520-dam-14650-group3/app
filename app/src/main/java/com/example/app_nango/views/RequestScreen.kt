package com.example.app_nango.views

import android.app.DatePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.app_nango.components.BottomBarHome
import com.example.app_nango.components.OpenChat
import com.example.app_nango.components.OpenCommentsButton
import com.example.app_nango.components.RequestCard
import com.example.app_nango.components.TopBarHome
import com.example.app_nango.components.TopBarPlans
import com.example.app_nango.viewmodel.RequestViewModel
import com.example.app_nango.components.OpenCommentsButton
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RequestsScreen(navController: NavHostController, requestsViewModel: RequestViewModel) {

    val typeOptions = listOf("All", "Reschedule", "Request")
    val statusOptions = listOf("All", "Confirmed", "Pending", "Rejected", "Canceled")

    var showDatePicker by remember { mutableStateOf(false) }
    val context = LocalContext.current
    var selectedDate by remember { mutableStateOf("") }

    // Mostrar calendario cuando el usuario toque el campo de fecha
    if (showDatePicker) {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = remember {
            DatePickerDialog(
                context,
                { _, selectedYear, selectedMonth, selectedDay ->
                    selectedDate = "$selectedDay/${selectedMonth + 1}/$selectedYear"
                    showDatePicker = false
                },
                year, month, day
            ).apply {
                setOnDismissListener { showDatePicker = false }
            }
        }

        DisposableEffect(Unit) {
            datePickerDialog.show()
            onDispose { datePickerDialog.dismiss() }
        }
    }

    var expandedType by remember { mutableStateOf(false) }
    var expandedStatus by remember { mutableStateOf(false) }

    val selectedType = requestsViewModel.selectedType.value
    val selectedStatus = requestsViewModel.selectedStatus.value

    Scaffold(
        bottomBar = { BottomBarHome(navController) },
        topBar = { TopBarHome(navController) },
        containerColor = Color(0xFFF3ECE4)
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF3ECE4))
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
            ) {

                Spacer(modifier = Modifier.height(8.dp))

                // Título
                Text(
                    text = "Requests",
                    fontSize = 28.sp,
                    color = Color(0xFF0F658D),
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 12.dp)
                )

                // --- Filtros en fila horizontal ---
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Dropdown Type
                    ExposedDropdownMenuBox(
                        expanded = expandedType,
                        onExpandedChange = { expandedType = !expandedType },
                        modifier = Modifier.weight(1f)
                    ) {
                        OutlinedTextField(
                            value = selectedType,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Type", fontSize = 14.sp) },
                            trailingIcon = {
                                Icon(
                                    imageVector = Icons.Default.ArrowDropDown,
                                    contentDescription = null,
                                    tint = Color(0xFF0F658D),
                                    modifier = Modifier.size(20.dp)
                                )
                            },
                            colors = TextFieldDefaults.colors(
                                focusedTextColor = Color.Black,
                                unfocusedTextColor = Color.Black,
                                focusedLabelColor = Color(0xFF0F658D),
                                unfocusedLabelColor = Color(0xFF0F658D),
                                focusedContainerColor = Color(0xFFF3ECE4),
                                unfocusedContainerColor = Color(0xFFF3ECE4),
                                cursorColor = Color(0xFF0F658D),
                                focusedIndicatorColor = Color(0xFF0F658D),
                                unfocusedIndicatorColor = Color(0xFFB0BEC5)
                            ),
                            modifier = Modifier.menuAnchor(),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = 14.sp)
                        )
                        ExposedDropdownMenu(
                            expanded = expandedType,
                            onDismissRequest = { expandedType = false }
                        ) {
                            typeOptions.forEach { option ->
                                DropdownMenuItem(
                                    text = { Text(option) },
                                    onClick = {
                                        requestsViewModel.selectedType.value = option
                                        expandedType = false
                                    }
                                )
                            }
                        }
                    }

                    // Dropdown Status
                    ExposedDropdownMenuBox(
                        expanded = expandedStatus,
                        onExpandedChange = { expandedStatus = !expandedStatus },
                        modifier = Modifier.weight(1f)
                    ) {
                        OutlinedTextField(
                            value = selectedStatus,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Status", fontSize = 14.sp) },
                            trailingIcon = {
                                Icon(
                                    Icons.Default.ArrowDropDown,
                                    contentDescription = null,
                                    tint = Color(0xFF0F658D),
                                    modifier = Modifier.size(20.dp)
                                )
                            },
                            colors = TextFieldDefaults.colors(
                                focusedTextColor = Color.Black,
                                unfocusedTextColor = Color.Black,
                                focusedLabelColor = Color(0xFF0F658D),
                                unfocusedLabelColor = Color(0xFF0F658D),
                                focusedContainerColor = Color(0xFFF3ECE4),
                                unfocusedContainerColor = Color(0xFFF3ECE4),
                                cursorColor = Color(0xFF0F658D),
                                focusedIndicatorColor = Color(0xFF0F658D),
                                unfocusedIndicatorColor = Color(0xFFB0BEC5)
                            ),
                            modifier = Modifier.menuAnchor(),
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = 14.sp)
                        )
                        ExposedDropdownMenu(
                            expanded = expandedStatus,
                            onDismissRequest = { expandedStatus = false }
                        ) {
                            statusOptions.forEach { option ->
                                DropdownMenuItem(
                                    text = { Text(option) },
                                    onClick = {
                                        requestsViewModel.selectedStatus.value = option
                                        expandedStatus = false
                                    }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // --- Campo de Fecha ---
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showDatePicker = true }
                ) {
                    OutlinedTextField(
                        value = selectedDate,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Date") },
                        placeholder = { Text("Select date") },
                        trailingIcon = {
                            Icon(
                                imageVector = Icons.Default.ArrowDropDown,
                                contentDescription = "Select date",
                                tint = Color(0xFF0F658D)
                            )
                        },
                        colors = TextFieldDefaults.colors(
                            focusedTextColor = Color.Black,
                            unfocusedTextColor = Color.Black,
                            focusedLabelColor = Color(0xFF0F658D),
                            unfocusedLabelColor = Color(0xFF0F658D),
                            focusedContainerColor = Color(0xFFF3ECE4),
                            unfocusedContainerColor = Color(0xFFF3ECE4),
                            cursorColor = Color(0xFF0F658D),
                            focusedIndicatorColor = Color(0xFF0F658D),
                            unfocusedIndicatorColor = Color(0xFFB0BEC5),
                            disabledTextColor = Color.Black,
                            disabledLabelColor = Color(0xFF0F658D),
                            disabledIndicatorColor = Color(0xFFB0BEC5),
                            disabledContainerColor = Color(0xFFF3ECE4)
                        ),
                        modifier = Modifier.fillMaxWidth(),
                        enabled = false
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // --- Lista de Requests ---
                val filteredRequests = requestsViewModel.requests.filter { request ->
                    (selectedType == "All" || request.type == selectedType) &&
                            (selectedStatus == "All" || request.status == selectedStatus) &&
                            (selectedDate.isBlank() || request.date == selectedDate)
                }

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentPadding = PaddingValues(bottom = 80.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (filteredRequests.isEmpty()) {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 32.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "No requests found",
                                    color = Color.Gray,
                                    fontSize = 16.sp
                                )
                            }
                        }
                    } else {
                        items(filteredRequests) { request ->
                            RequestCard(request)
                        }
                    }
                }
            }

            // --- Botón View Comments (posicionado fijo en la esquina inferior izquierda) ---
            Button(
                onClick = { /* TODO: navegar a comentarios */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38804F)),
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 24.dp, bottom = 16.dp)
                    .height(48.dp)
            ) {
                Text(
                    text = "View Comments",
                    color = Color.White,
                    fontSize = 14.sp
                )
            }

            // --- Ícono de Chat (posicionado fijo en la esquina inferior derecha) ---
            OpenChat(navController)
            OpenCommentsButton(navController)
        }
    }
}