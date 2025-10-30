package com.example.edufinance.ui.utils

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

// Clase que monitorea el estado de la conexión a Internet en tiempo real
class NetworkMonitor(context: Context) {
    // Se obtiene el servicio del sistema que gestiona las conexiones de red
    private val connectivityManager =
        context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

    // Flujo interno mutable que almacena el estado de la conexión (true si hay conexión, false si no)
    private val _isConnected = MutableStateFlow(true)
    // Flujo público e inmutable para observar los cambios de conexión desde otras partes de la app
    val isConnected = _isConnected.asStateFlow()

    // Bloque de inicialización: se ejecuta automáticamente al crear la instancia de la clase
    init {
        // Se construye una solicitud de red para monitorear la capacidad de Internet
        val networkRequest = NetworkRequest.Builder()
            .addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
            .build()

        // Se registra un callback que escucha los cambios en la conectividad
        connectivityManager.registerNetworkCallback(networkRequest, object : ConnectivityManager.NetworkCallback() {
            // Se activa cuando la conexión a Internet está disponible
            override fun onAvailable(network: Network) {
                _isConnected.value = true
            }

            // Se activa cuando se pierde la conexión a Internet
            override fun onLost(network: Network) {
                _isConnected.value = false
            }
        })
    }
}

