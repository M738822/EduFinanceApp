package com.example.edufinance.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.edufinance.ui.screens.*
import com.example.edufinance.ui.viewmodel.DashboardViewModel
import com.example.edufinance.ui.viewmodel.RemindersViewModel

// Clase sellada que define las rutas de navegación de la aplicación.
// Cada objeto representa una pantalla única y su identificador de ruta.
sealed class Screen(val route: String) {
    object Welcome : Screen("welcome")
    object Login : Screen("login")
    object Register : Screen("register")
    object Dashboard : Screen("dashboard")
    object Budget : Screen("budget")
    object Reminders : Screen("reminders")
}

@Composable
fun AppNavGraph(
    navController: NavHostController, // Controlador que gestiona la navegación entre pantallas
    modifier: Modifier = Modifier     // Permite aplicar modificaciones de diseño al contenedor
) {
    // Define el grafo de navegación principal de la app. Aquí se registran todas las pantallas
    // y se establece la pantalla inicial que se mostrará al abrir la aplicación.
    NavHost(
        navController = navController,
        startDestination = Screen.Welcome.route,
        modifier = modifier
    ) {
        // Pantalla de bienvenida. Ofrece las opciones de iniciar sesión o registrarse.
        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onLoginClick = { navController.navigate(Screen.Login.route) },
                onRegisterClick = { navController.navigate(Screen.Register.route) }
            )
        }

        // Pantalla de inicio de sesión. Permite acceder al Dashboard o volver atrás.
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    // Si el usuario inicia sesión correctamente, se navega al Dashboard
                    // y se pasa un argumento opcional para mostrar un recordatorio.
                    navController.navigate(Screen.Dashboard.route + "?showReminder=true") {
                        // Elimina la pantalla de login del historial para evitar volver atrás.
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    // Permite ir a la pantalla de registro si el usuario no tiene cuenta.
                    navController.navigate(Screen.Register.route)
                },
                onBackClick = {
                    // Regresa a la pantalla anterior en la pila de navegación.
                    navController.popBackStack()
                }
            )
        }

        // Pantalla de registro de usuario. Permite crear una cuenta y volver al login.
        composable(Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = {
                    // Una vez registrado el usuario, vuelve a la pantalla de login.
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    // Si ya tiene cuenta, puede regresar manualmente al login.
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                },
                onBackClick = {
                    // Opción para volver atrás sin completar el registro.
                    navController.popBackStack()
                }
            )
        }

        // Pantalla principal (Dashboard). Muestra la vista general del usuario.
        composable(
            route = Screen.Dashboard.route + "?showReminder={showReminder}",
            arguments = listOf(
                navArgument("showReminder") {
                    type = NavType.BoolType
                    defaultValue = false
                }
            )
        ) { backStackEntry ->
            // Recupera el valor del argumento para mostrar o no un recordatorio.
            val showReminder = backStackEntry.arguments?.getBoolean("showReminder") == true

            // Obtiene el ViewModel asociado al Dashboard para mantener el estado.
            val dashboardViewModel: DashboardViewModel = viewModel()

            // Muestra la pantalla principal con la opción de mostrar un pop-up inicial.
            MainScreen(
                navController = navController,
                viewModel = dashboardViewModel,
                showReminderOnStart = showReminder
            )
        }

        // Pantalla de presupuesto. Permite visualizar el control de gastos semanales.
        composable(Screen.Budget.route) {
            val dashboardViewModel: DashboardViewModel = viewModel()
            BudgetScreen(viewModel = dashboardViewModel)
        }

        // Pantalla de recordatorios financieros. Gestiona notificaciones o alertas del usuario.
        composable(Screen.Reminders.route) {
            val remindersViewModel: RemindersViewModel = viewModel()
            RemindersScreen(viewModel = remindersViewModel)
        }
    }
}



















