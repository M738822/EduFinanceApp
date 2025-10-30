package com.example.edufinance.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.edufinance.ui.viewmodel.DashboardViewModel
import com.example.edufinance.ui.viewmodel.RemindersViewModel
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.edufinance.ui.utils.NetworkMonitor
import com.example.edufinance.R
import androidx.compose.ui.res.painterResource

@Composable
fun MainScreen(
    navController: NavHostController,
    viewModel: DashboardViewModel,
    showReminderOnStart: Boolean = false
) {
    // ViewModel específico para la pantalla de recordatorios
    val remindersVM: RemindersViewModel = viewModel()

    // Estado que guarda la sección actual seleccionada en la barra inferior
    var selectedItem by rememberSaveable { mutableStateOf("dashboard") }

    // Obtiene el primer recordatorio disponible (si hay alguno)
    val lastReminder = remindersVM.reminders.firstOrNull()

    // Definición de colores principales de la interfaz
    val GreenPrimaryDark = Color(0xFF53B38A)
    val AccentYellow = Color(0xFFFFD166)
    val White = Color.White

    // Contexto de la app (necesario para acceder a recursos o mostrar mensajes)
    val context = LocalContext.current

    // Estado para controlar los mensajes tipo snackbar (avisos breves en pantalla)
    val snackbarHostState = remember { SnackbarHostState() }

    // Controla si se muestra el diálogo del recordatorio al iniciar
    var showGate by rememberSaveable { mutableStateOf(showReminderOnStart) }

    // Controla si se muestra el diálogo de advertencia de red
    var showNoInternet by rememberSaveable { mutableStateOf(false) }

    // Variables para almacenar el título y texto del diálogo actual
    var dialogMessage by remember { mutableStateOf("") }
    var dialogTitle by remember { mutableStateOf("") }

    // Instancia del monitor de red para detectar cambios en la conexión a Internet
    val networkMonitor = remember { NetworkMonitor(context) }

    // Estado que se actualiza automáticamente según la conectividad
    val isConnected by networkMonitor.isConnected.collectAsStateWithLifecycle()

    // Efecto lanzado cada vez que cambia el estado de la conexión
    LaunchedEffect(isConnected) {
        // Si no hay conexión, configuramos el mensaje del diálogo de advertencia
        if (!isConnected) {
            dialogTitle = "Sin conexión a Internet"
            dialogMessage = "Parece que no tienes conexión. Algunas funciones pueden no estar disponibles."
            showNoInternet = true
        }
    }

    // Si hay que mostrar un diálogo (por recordatorio o por red), se despliega aquí
    if (showNoInternet || showGate) {
        AlertDialog(
            // Se evita el cierre automático al presionar fuera del cuadro
            onDismissRequest = { /* Evita el cierre con clic externo */ },
            title = {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    // Muestra una imagen diferente si el aviso es por falta de conexión
                    if (showNoInternet) {
                        Image(
                            painter = painterResource(id = R.drawable.no_internet),
                            contentDescription = "Sin conexión",
                            modifier = Modifier
                                .size(90.dp)
                                .padding(bottom = 8.dp)
                                .align(Alignment.CenterHorizontally)
                        )
                    }
                    // Título del cuadro de diálogo (varía según el tipo de aviso)
                    Text(
                        text = if (showGate) "Aviso" else dialogTitle,
                        color = Color(0xFFFF0000),
                        fontSize = 20.sp
                    )
                }
            },
            text = {
                // Texto del diálogo: recordatorio o mensaje de red
                Text(
                    text = if (showGate)
                        (lastReminder?.text ?: "No tienes recordatorios de pagos pendientes.")
                    else dialogMessage,
                    color = Color(0xFF121212)
                )
            },
            confirmButton = {},
            // Botón para cerrar el diálogo manualmente
            dismissButton = {
                TextButton(
                    onClick = {
                        showGate = false
                        showNoInternet = false
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = Color(0xFF0000FF))
                ) {
                    Text("✕ Cerrar")
                }
            },
            containerColor = Color.White,
            tonalElevation = 6.dp
        )
    }

    // Definición de las pantallas disponibles en la barra inferior
    val items = listOf(
        "dashboard" to Icons.Default.MonetizationOn,
        "budget" to Icons.Default.AccountBalanceWallet,
        "savings" to Icons.Default.Savings,
        "reminders" to Icons.Default.Notifications,
        "settings" to Icons.Default.Settings
    )

    // Estructura principal de la pantalla, con barra inferior y snackbar configurado
    Scaffold(
        modifier = Modifier.background(White),

        // Host que muestra los mensajes tipo snackbar cuando se necesiten
        snackbarHost = {
            SnackbarHost(snackbarHostState) { data ->
                Snackbar(
                    containerColor = Color(0xFFB00020), // Fondo rojo indicando error
                    contentColor = Color.White
                ) {
                    // Contenido visual del snackbar: ícono + texto
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.no_internet),
                            contentDescription = "Sin conexión",
                            modifier = Modifier.size(24.dp)
                        )
                        Text(text = data.visuals.message)
                    }
                }
            }
        },

        // Barra de navegación inferior con los íconos y nombres de las secciones
        bottomBar = {
            NavigationBar(
                containerColor = GreenPrimaryDark,
                tonalElevation = 3.dp
            ) {
                items.forEach { (route, icon) ->
                    // Verifica si el ítem actual está seleccionado
                    val isSelected = selectedItem == route
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { selectedItem = route }, // Cambia de sección
                        icon = {
                            Icon(
                                icon,
                                contentDescription = route,
                                tint = if (isSelected) AccentYellow else White
                            )
                        },
                        // Etiqueta textual que se muestra debajo del ícono
                        label = {
                            Text(
                                when (route) {
                                    "dashboard" -> "Ingresos"
                                    "budget" -> "Gastos"
                                    "savings" -> "Ahorros"
                                    "reminders" -> "Recordatorios"
                                    "settings" -> "Configuración"
                                    else -> route
                                },
                                fontSize = 9.sp,
                                color = if (isSelected) AccentYellow else White
                            )
                        },
                        alwaysShowLabel = true,
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = AccentYellow,
                            unselectedIconColor = White,
                            selectedTextColor = AccentYellow,
                            unselectedTextColor = White,
                            indicatorColor = Color.Transparent
                        )
                    )
                }
            }
        }
    ) { padding ->
        // Según la opción seleccionada, se muestra la pantalla correspondiente
        when (selectedItem) {
            "dashboard" -> DashboardScreen(viewModel)
            "budget" -> BudgetScreen(viewModel)
            "savings" -> SavingsScreen(viewModel)
            "reminders" -> RemindersScreen(viewModel = remindersVM)
        }
    }
}











