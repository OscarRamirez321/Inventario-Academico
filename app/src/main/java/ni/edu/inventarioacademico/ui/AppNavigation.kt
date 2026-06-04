package ni.edu.inventarioacademico.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ni.edu.inventarioacademico.viewmodel.InventarioViewModel

@Composable
fun AppNavigation(viewModel: InventarioViewModel) {
    // El NavController es el motor que maneja los viajes entre pantallas
    val navController = rememberNavController()

    // Definimos las rutas (como si fueran URLs en una página web)
    NavHost(navController = navController, startDestination = "dashboard") {

        // Ruta 1: El Dashboard
        composable("dashboard") {
            DashboardScreen(
                viewModel = viewModel,
                onNavigateToRegistro = {
                    navController.navigate("registro_equipo")
                }
            )
        }

        // Ruta 2: El Formulario de Registro
        composable("registro_equipo") {
            RegistroEquipoScreen(
                viewModel = viewModel,
                onVolver = {
                    navController.popBackStack() // Destruye la pantalla actual y vuelve atrás
                }
            )
        }
    }
}