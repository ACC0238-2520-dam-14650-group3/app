package com.example.app_nango.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.app_nango.modelo.beans.RouteData
import com.example.app_nango.modelo.db.AppDataBase
import kotlinx.coroutines.launch

class RoutesViewModel(application: Application) : AndroidViewModel(application) {
    private val db = Room.databaseBuilder(
        application,
        AppDataBase::class.java,
        "app_database"
    ).build()


    var routeList = mutableStateListOf<RouteData>()
        private set

    init {
        loadRoutes()
    }

    private fun loadRoutes() {
        viewModelScope.launch {
            val routes = db.routeDao().getAllRoutes()
            routeList.clear()
            routeList.addAll(routes.map {
                RouteData(
                    it.id,
                    it.startingPoint,
                    it.destination,
                    it.departureDate,
                    it.departureTime,
                    it.groupFare,
                    it.availableSeats
                )
            })
        }
    }

    fun addRoute(route: RouteData) {
        routeList.add(route)
        viewModelScope.launch {
            db.routeDao().insertRoute(
                RouteData(
                    startingPoint = route.startingPoint,
                    destination = route.destination,
                    departureDate = route.departureDate,
                    departureTime = route.departureTime,
                    groupFare = route.groupFare,
                    availableSeats = route.availableSeats
                )
            )
        }
    }
}


/*
class RoutesViewModel : ViewModel() {
    var routeList = mutableStateListOf<RouteData>()
        private set

    fun addRoute(route: RouteData) {
        routeList.add(route)
    }
} */