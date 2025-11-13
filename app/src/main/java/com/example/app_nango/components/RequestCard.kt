package com.example.app_nango.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material.icons.outlined.PersonRemove
import androidx.compose.material3.*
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
import com.example.app_nango.modelo.beans.RequestData
import com.example.app_nango.views.RequestPopUps

@Composable
fun RequestCard(request: RequestData) {

    var showAcceptRequestPopUp by remember { mutableStateOf(false) }
    var showDeclineRequestPopUp by remember { mutableStateOf(false) }
    var showAddUserToChatPopUp by remember { mutableStateOf(false) }


    Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            // --- Header ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Request", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(request.status, color = Color(0xFF0F658D), fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(4.dp))
            Text("Trip: ${request.tripDestination}", fontWeight = FontWeight.Medium)

            Spacer(modifier = Modifier.height(8.dp))

            // --- User info and actions ---
            Row(verticalAlignment = Alignment.CenterVertically) {

                // Info del usuario y mensaje
                Column(modifier = Modifier.weight(1f)) {
                    // Ícono y nombre en la misma línea
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "User",
                            tint = Color(0xFF0F658D)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = request.passengerName,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = request.message,
                        fontSize = 13.sp,
                        color = Color.DarkGray,
                        modifier = Modifier.width(240.dp)
                    )

                    Text(
                        text = request.date,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }

                // --- Column of icons (Accept / Message / Reject) ---
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Outlined.PersonAdd,
                        contentDescription = "Accept",
                        tint = Color(0xFF38804F),
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { showAcceptRequestPopUp = true }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Icon(
                        imageVector = Icons.Default.Message,
                        contentDescription = "Message",
                        tint = Color(0xFF0F658D),
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { showAddUserToChatPopUp = true}
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Icon(
                        imageVector = Icons.Outlined.PersonRemove,
                        contentDescription = "Reject",
                        tint = Color(0xFFD32F2F),
                        modifier = Modifier
                            .size(24.dp)
                            .clickable {showDeclineRequestPopUp = true}
                    )
                }
            }


        }
    }

    if (showAcceptRequestPopUp) {
        RequestPopUps(
            title = "Are you sure?",
            message = "Do you want to accept the request?",
            onConfirm = {
                {/*TODO: LOGICA PARA AÑADIR USUARIO A RUTA*/}
                showAcceptRequestPopUp = false
            },
            onDismiss = {
                showAcceptRequestPopUp = false
            },
            confirmText = "Accept",
            dismissText = "Cancel"
        )
    }

    if (showDeclineRequestPopUp) {
        RequestPopUps(
            title = "Are you sure?",
            message = "Do you want to reject the request?",
            onConfirm = {
                {/*TODO: LOGICA PARA RECHAZAR USUARIO DE RUTA*/}
                showDeclineRequestPopUp = false
            },
            onDismiss = {
                showDeclineRequestPopUp = false
            },
            confirmText = "Accept",
            dismissText = "Cancel"
        )
    }

    if (showAddUserToChatPopUp) {
        RequestPopUps(
            title = "Are you sure?",
            message = "Do you want to add them to the group chat?",
            onConfirm = {
                {/*TODO: LOGICA PARA AÑADIR USUARIO A CHAT*/}
                showAddUserToChatPopUp = false
            },
            onDismiss = {
                showAddUserToChatPopUp = false
            },
            confirmText = "Accept",
            dismissText = "Cancel"
        )
    }
}
