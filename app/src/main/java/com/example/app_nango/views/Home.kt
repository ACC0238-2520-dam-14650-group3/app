package com.example.app_nango.views
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.app_nango.R
import com.example.app_nango.components.BottomBarHome
import com.example.app_nango.components.OpenChat
import com.example.app_nango.components.TopBarHome
import com.example.app_nango.components.OpenCommentsButton

// ===================================
// 7. HOME
// ===================================
@Composable
fun Home(navController: NavHostController) {
    Scaffold(
        topBar = { TopBarHome(navController) },
        bottomBar = { BottomBarHome(navController) },
        containerColor = Color(0xFFF3ECE4)
    ) { innerPadding ->

        Box(modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
        ) {
            // Contenido principal
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = R.drawable.imagelogo),
                    contentDescription = "Imagen de inicio",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(30.dp))

                Text(
                    text = "Where are we going",
                    fontSize = 26.sp,
                    color = Color(0xFF0F658D),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "today?",
                    fontSize = 26.sp,
                    color = Color(0xFF0F658D),
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(40.dp))

                Button(
                    onClick = { navController.navigate("routesForm") },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38804F)),
                    modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .height(60.dp)
                ) {
                    Text(
                        text = "Post a ride",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(modifier = Modifier.height(40.dp))

                Button (
                    onClick = { navController.navigate("plan") },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38804F)),
                    modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .height(60.dp)
                ) {
                    Text(
                        text = "Upgrade Plan",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            OpenChat(navController)
            OpenCommentsButton(navController)
        }
    }
}
