package com.example.app_nango.modelo.beans

data class RouteData(
    val startingPoint: String,
    val destination: String,
    val departureDate: String,
    val departureTime: String,
    val groupFare: String,
    val availableSeats: String
)