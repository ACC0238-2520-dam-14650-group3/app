package com.example.app_nango.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.app_nango.modelo.beans.RouteData


class RoutesViewModel : ViewModel() {
    var routeList = mutableStateListOf<RouteData>()
        private set

    fun addRoute(route: RouteData) {
        routeList.add(route)
    }
}