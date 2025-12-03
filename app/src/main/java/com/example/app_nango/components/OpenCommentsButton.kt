package com.example.app_nango.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddComment
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun OpenCommentsButton(navController: NavHostController) {
    Box(modifier = Modifier.fillMaxSize()) {
        // Contenedor del botón flotante
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart) // Alinea el botón en la esquina inferior derecha
                .padding(16.dp) // Añade un poco de espacio desde los bordes
                .clip(RoundedCornerShape(50)) // Redondea las esquinas para hacerlo circular
                .background(Color(0xFF5B92AA)) // Color de fondo del botón
                .clickable {
                    // Acción de navegación al hacer clic.
                    // Asegúrate de tener una ruta "commentsScreen" en tu grafo de navegación.
                    navController.navigate("commentsScreen")
                }
                .padding(horizontal = 20.dp, vertical = 12.dp) // Espaciado interno del botón
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp) // Espacio entre el ícono y el texto
            ) {
                Icon(
                    imageVector = Icons.Default.AddComment, // Ícono para "Open Comments"
                    contentDescription = "Open Comments",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
                Text(
                    text = "Open Comments",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
