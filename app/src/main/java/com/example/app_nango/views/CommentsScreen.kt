package com.example.app_nango.views

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.app_nango.components.TopBarPlans // 1. Importa tu TopBarPlans

// ... (El data class CommentData y la lista sampleComments se mantienen igual)
data class CommentData(
    val id: Int,
    val userName: String,
    val rating: Int,
    val commentText: String
)

val sampleComments = listOf(
    CommentData(1, "Ana Gómez", 5, "Un viaje excelente. El conductor, Juan, fue muy profesional y amable. El auto estaba impecable y llegamos a tiempo. ¡Muy recomendado!"),
    CommentData(2, "Carlos Ruiz", 4, "Buena conducción y ruta eficiente. El único detalle es que la música estaba un poco alta para mi gusto, pero por lo demás todo bien."),
    CommentData(3, "Lucía Fernández", 5, "¡El mejor viaje que he tenido! El conductor fue muy conversador y me dio excelentes recomendaciones locales. Se sintió como viajar con un amigo."),
    CommentData(4, "David Morales", 3, "El viaje fue aceptable, aunque el conductor parecía un poco perdido y tuvo que usar el GPS constantemente para una ruta simple."),
    CommentData(5, "Sofía Castillo", 2, "No fue una buena experiencia. El conductor tomó una ruta mucho más larga de lo necesario y el aire acondicionado no funcionaba.")
)

@Composable
fun CommentsScreen(navController: NavHostController) {
    Scaffold(
        // 2. Usa el TopBarPlans y pásale el navController
        topBar = { TopBarPlans(navController = navController) },
        // 3. Ajusta el color de fondo del Scaffold para que coincida
        containerColor = Color(0xFFF3ECE4)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // 4. Mueve el título "Comentarios" aquí, debajo del TopBar
            Text(
                text = "Comentarios",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black, // Color de texto ajustado
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
            ) {
                items(sampleComments) { comment ->
                    CommentCard(comment = comment)
                }
            }
        }
    }
}

@Composable
fun CommentCard(comment: CommentData) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        // 5. Ajusta el color de la tarjeta para que tenga buen contraste
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Icono de usuario",
                    modifier = Modifier.size(24.dp),
                    tint = Color.Gray // Tinte del ícono
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = comment.userName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.Black, // Color de texto
                    modifier = Modifier.weight(1f)
                )

                RatingBar(rating = comment.rating)
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = comment.commentText,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = Color.DarkGray // Color de texto
            )
        }
    }
}

// ... (El composable RatingBar y las Previews se mantienen igual)
@Composable
fun RatingBar(rating: Int, maxRating: Int = 5) {
    Row {
        repeat(rating) {
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = "Estrella llena",
                tint = Color(0xFFFFC107), // Tono de amarillo más estándar
                modifier = Modifier.size(18.dp)
            )
        }
        repeat(maxRating - rating) {
            Icon(
                imageVector = Icons.Default.StarBorder,
                contentDescription = "Estrella vacía",
                tint = Color.Gray,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CommentsScreenPreview() {
    val navController = rememberNavController()
    CommentsScreen(navController = navController)
}
