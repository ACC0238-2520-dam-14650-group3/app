package com.example.app_nango.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class ProfileViewModel : ViewModel() {
    var profileImageUri by mutableStateOf<Uri?>(null)
    var universityImageUri by mutableStateOf<Uri?>(null)
}