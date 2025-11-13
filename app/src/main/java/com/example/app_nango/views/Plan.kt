package com.example.app_nango.views

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.app_nango.components.TopBarPlans


// ===================================
// SELECCIÓN DE PLANES DESDE APP
//


@Composable
fun Plan(navController: NavHostController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3ECE4))
    ) {

        TopBarPlans(navController)

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF3ECE4))
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            item {
                Divider(modifier = Modifier.height(16.dp), color = Color(0xFFF3ECE4))
            }

            item {
                Text(
                    text = "Select Plan",
                    color = Color(0xFF0F658D),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(vertical = 16.dp)
                )
            }

            // === PLANES ===

            item {
                PlanCard(
                    title = "Basic",
                    price = "Free",
                    frequency = "Always",
                    features = listOf(
                        "Basic plan of Ñango",
                        "Create routes and requests",
                        "Customize your profile"
                    ),
                    navController = navController
                )
            }

            item {
                PlanCard(
                    title = "National Future",
                    price = "S/.80",
                    frequency = "month",
                    features = listOf(
                        "Basic debt management tools",
                        "Income and expenses tracking",
                        "Budget creation tools",
                        "Access to standard financial education materials",
                    ),
                    navController = navController
                )
            }
            item {
                PlanCard(
                    title = "Pro Generation",
                    price = "S/.150",
                    frequency = "month",
                    features = listOf(
                        "All Pro Generation features",
                        "Personalized financial consulting",
                        "Priority customer support" ),
                    navController = navController

                )

            }
        }
    }
}

@Composable
fun PlanCard(
    title: String,
    price: String,
    frequency: String,
    features: List<String>,
    navController: NavHostController
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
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

            // Features
            for (feature in features) {
                Text(
                    text = "• $feature",
                    fontSize = 14.sp,
                    color = Color.DarkGray,
                    modifier = Modifier.padding(vertical = 2.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Button
            Button(
                onClick = {
                    val t = Uri.encode(title)
                    val p = Uri.encode(price)
                    val f = Uri.encode(frequency)
                    navController.navigate("checkout/$t/$p/$f")
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38804F)),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(45.dp)
            ) {
                Text(
                    text = "Apply",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}