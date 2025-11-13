package com.example.app_nango.modelo.beans

data class RequestData(
    val id: Int,
    val type: String,
    val status: String,
    val tripDestination: String,
    val passengerName: String,
    val message: String,
    val date: String
)