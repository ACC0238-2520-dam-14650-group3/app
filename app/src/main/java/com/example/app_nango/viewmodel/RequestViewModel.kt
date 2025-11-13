package com.example.app_nango.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.app_nango.modelo.beans.RequestData


/*
* =========
* REQUEST VIEW MODEL
* (DATOS MOCKEADOS)
* */

class RequestViewModel: ViewModel() {
    var selectedType = mutableStateOf("All")
    var selectedStatus = mutableStateOf("All")

    var requests = mutableStateListOf<RequestData>()
        private set

    init {
        // Datos simulados
        requests.addAll(
            listOf(
                RequestData(1, "Request", "Pending", "Miraflores - UPC Monterrico", "Carlos Peña", "Has sent a request, you can review and accept it if you are available for the trip.", "12/11/2025"),
                RequestData(2, "Reschedule", "Confirmed", "Surco - UPC VILLA", "María López", "Request to reschedule the trip for tomorrow.", "11/11/2025"),
                RequestData(3, "Request", "Rejected", "San Miguel - U. LIMA", "Pedro Ruiz", "Has sent a request, you can review and accept it if you are available for the trip.", "10/11/2025")
            )
        )
    }
}