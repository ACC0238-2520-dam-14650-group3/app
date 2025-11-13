package com.example.app_nango.modelo.beans

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "routes")
data class RouteData(

    @PrimaryKey(autoGenerate = true) val id: Int = 0,

    val startingPoint: String,
    val destination: String,
    val departureDate: String,
    val departureTime: String,
    val groupFare: String,
    val availableSeats: String
)