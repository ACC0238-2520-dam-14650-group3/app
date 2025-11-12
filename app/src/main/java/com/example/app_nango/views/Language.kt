package com.example.app_nango.views

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

// ===================================
// LANGUAGE SELECTION
// ===================================
@Composable
fun Language(navController: NavHostController, context: Context) {
    val pref: SharedPreferences? = context.getSharedPreferences("nango_prefs", Context.MODE_PRIVATE)

    // Read current language
    val currentLanguage: String = pref?.getString("language", "English") ?: "English"

    var selectedLanguage by remember { mutableStateOf(currentLanguage) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3ECE4))
            .padding(20.dp)
            .padding(top = 30.dp)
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
                text = "Language",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F658D)
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        // Language Options
        LanguageOption(
            code = "(ES)",
            language = "Español",
            isSelected = selectedLanguage == "Español",
            onClick = {
                selectedLanguage = "Español"
                val editor: SharedPreferences.Editor = pref!!.edit()
                editor.putString("language", "Español")
                editor.apply()
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        LanguageOption(
            code = "(EN)",
            language = "English",
            isSelected = selectedLanguage == "English",
            onClick = {
                selectedLanguage = "English"
                val editor: SharedPreferences.Editor = pref!!.edit()
                editor.putString("language", "English")
                editor.apply()
            }
        )
    }
}

@Composable
fun LanguageOption(code: String, language: String, isSelected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .border(
                width = 2.dp,
                color = if (isSelected) Color(0xFF38804F) else Color(0xFFD0D0D0),
                shape = RoundedCornerShape(12.dp)
            ),
        shape = RoundedCornerShape(12.dp),
        color = Color.White,
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = code,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF0F658D)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = language,
                    fontSize = 16.sp,
                    color = Color.Black
                )
            }

            Checkbox(
                checked = isSelected,
                onCheckedChange = { onClick() },
                colors = CheckboxDefaults.colors(
                    checkedColor = Color(0xFF38804F),
                    uncheckedColor = Color(0xFFD0D0D0),
                    checkmarkColor = Color.White
                )
            )
        }
    }
}