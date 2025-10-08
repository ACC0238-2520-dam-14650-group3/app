package com.example.app_nango.views


import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter
import com.example.app_nango.viewmodel.ProfileViewModel


// ===================================
// 5. PROFILE VERIFICATION - STUDENT (actualizado)
// ===================================
@Composable
fun ProfileVerification(navController: NavHostController, profileViewModel: ProfileViewModel) {
    var email by remember { mutableStateOf("junior245@gmail.com") }
    var phone by remember { mutableStateOf("999493821") }
    var plan by remember { mutableStateOf("Premium") }
    var carModel by remember { mutableStateOf("Toyota Yaris") }
    var licensePlate by remember { mutableStateOf("AEU - 717") }
    var universityID by remember { mutableStateOf("") }

    // Usa directamente el estado del ViewModel
    val profileImageUri = profileViewModel.profileImageUri
    val universityImageUri = profileViewModel.universityImageUri

    val launcherProfile = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        profileViewModel.profileImageUri = uri
    }

    val launcherUniversity = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        profileViewModel.universityImageUri = uri
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3ECE4))
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Profile Verification",
            fontSize = 26.sp,
            color = Color(0xFF0F658D),
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 20.dp)
        )

        Text(
            "Welcome, we’d like you to add your details to verify your profile as a driver.",
            textAlign = TextAlign.Center,
            color = Color(0xFF6B6B6B),
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Imagen circular de perfil
        Box(
            modifier = Modifier
                .size(130.dp)
                .clip(CircleShape)
                .background(Color.White)
                .clickable { launcherProfile.launch("image/*") },
            contentAlignment = Alignment.Center
        ) {
            if (profileImageUri != null) {
                Image(
                    painter = rememberAsyncImagePainter(profileImageUri),
                    contentDescription = "Profile Photo",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Upload",
                    tint = Color(0xFF6B6B6B),
                    modifier = Modifier.size(80.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        // Campos del formulario
        ProfileText(label = "License Type:", rightText = "Upload document") { launcherProfile.launch("image/*") }
        ProfileText(label = "Email:", rightText = email)
        ProfileText(label = "Phone Number:", rightText = phone)
        ProfileText(label = "Plan:", rightText = plan)
        ProfileText(label = "Car Model:", rightText = carModel)
        ProfileText(label = "License Plate:", rightText = licensePlate)



        ProfileText("Select your profile", rightText = "")
        Row(horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier.fillMaxWidth()) {
            RadioButton(selected = false, onClick = { })
            Text("Family")
            RadioButton(selected = true, onClick = { })
            Text("Student")
        }

        Spacer(modifier = Modifier.height(10.dp))

        ProfileText(label = "University ID:", rightText = "Upload document") { launcherUniversity.launch("image/*") }

        Spacer(modifier = Modifier.height(30.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Button(
                onClick = { navController.navigate("login") },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC0C0C0)),
                modifier = Modifier.weight(1f).padding(end = 8.dp)
            ) { Text("Cancel", color = Color.Black) }

            Button(
                onClick = { navController.navigate("home") },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38804F)),
                modifier = Modifier.weight(1f).padding(start = 8.dp)
            ) { Text("Confirm", color = Color.White) }
        }
    }
}

// Subcomposable reutilizable para cada fila de datos
@Composable
fun ProfileText(label: String, rightText: String, onClick: (() -> Unit)? = null) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, color = Color(0xFF6B6B6B))
        if (onClick != null) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { onClick() }) {
                Icon(imageVector = Icons.Default.Edit, contentDescription = null, tint = Color(0xFF0F658D))
                Spacer(modifier = Modifier.width(4.dp))
                Text(rightText, color = Color(0xFF0F658D))
            }
        } else {
            Text(rightText, color = Color(0xFF000000))
        }
    }
}