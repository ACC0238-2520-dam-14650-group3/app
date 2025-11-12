package com.example.app_nango.views

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter
import com.example.app_nango.viewmodel.ProfileViewModel

// ===================================
// MY PROFILE - EDIT PROFILE
// ===================================
@Composable
fun MyProfile(navController: NavHostController, profileViewModel: ProfileViewModel) {
    var name by remember { mutableStateOf("Junior Castillo") }
    var email by remember { mutableStateOf("junior245@gmail.com") }
    var phone by remember { mutableStateOf("999493821") }
    var plan by remember { mutableStateOf("Premium") }
    var carModel by remember { mutableStateOf("Toyota Yaris") }
    var licensePlate by remember { mutableStateOf("AEU - 717") }
    var profileStatus by remember { mutableStateOf("Student") }
    var licenseApproved by remember { mutableStateOf(true) }

    val profileImageUri = profileViewModel.profileImageUri
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        profileViewModel.profileImageUri = uri
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3ECE4))
            .padding(20.dp)
            .padding(top = 30.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top bar with back button and title
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            IconButton(
                onClick = { navController.navigateUp() },
                modifier = Modifier.align(Alignment.CenterStart)
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color(0xFF0F658D)
                )
            }

            Text(
                text = "My Profile",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F658D)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Welcome, we'd like you to add your details to verify\nyour profile as a driver.",
            fontSize = 14.sp,
            color = Color(0xFF6B6B6B),
            modifier = Modifier.padding(horizontal = 10.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Profile Image with Edit Icon
        Box(
            modifier = Modifier
                .size(130.dp)
                .clip(CircleShape)
                .background(Color(0xFFB8E6C9))
                .clickable { launcher.launch("image/*") },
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

            // Edit icon overlay
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .size(35.dp)
                    .clip(CircleShape)
                    .background(Color.White)
                    .clickable { launcher.launch("image/*") },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Edit",
                    tint = Color(0xFF0F658D),
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // License Type with Approved Badge
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("License Type:", color = Color(0xFF0F658D), fontWeight = FontWeight.SemiBold)
            if (licenseApproved) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xFFB8E6C9)
                ) {
                    Text(
                        text = "✓ Approved",
                        color = Color(0xFF38804F),
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
            }
        }

        Divider(color = Color(0xFFD0D0D0), thickness = 1.dp, modifier = Modifier.padding(vertical = 4.dp))

        // Profile Fields
        ProfileEditField(label = "Name", value = name)
        ProfileEditField(label = "Email", value = email)
        ProfileEditField(label = "Phone Number", value = phone)
        ProfileEditField(label = "Plan", value = plan)
        ProfileEditField(label = "Car Model", value = carModel)
        ProfileEditField(label = "License Plate", value = licensePlate)

        Spacer(modifier = Modifier.height(10.dp))

        // Profile Status Dropdown
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Profile Status", color = Color(0xFF0F658D), fontWeight = FontWeight.SemiBold)
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color.White,
                modifier = Modifier.clickable { /* Show dropdown */ }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = profileStatus, color = Color.Black)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("▼", fontSize = 10.sp, color = Color(0xFF6B6B6B))
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = { navController.navigateUp() },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB0C4D4)),
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
            ) {
                Text("Cancel", color = Color.Black, fontSize = 16.sp)
            }

            Button(
                onClick = {
                    // Save profile changes
                    navController.navigateUp()
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38804F)),
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
            ) {
                Text("Save", color = Color.White, fontSize = 16.sp)
            }
        }
    }
}

@Composable
fun ProfileEditField(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, color = Color(0xFF0F658D), fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
        Text(value, color = Color.Black, fontSize = 15.sp)
    }
    Divider(color = Color(0xFFD0D0D0), thickness = 1.dp, modifier = Modifier.padding(vertical = 4.dp))
}