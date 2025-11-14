package com.example.app_nango.modelo.beans

data class RegisterData(
    val userId: String,
    val userType: String,
    val fullName: String,
    val licenseNumber: String? = null,
    val bio: String
)