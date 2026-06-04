package ni.edu.inventarioacademico

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import ni.edu.inventarioacademico.data.InventarioDatabase
import ni.edu.inventarioacademico.repository.InventarioRepository
import ni.edu.inventarioacademico.ui.AppNavigation
import ni.edu.inventarioacademico.ui.theme.InventarioAcademicoTheme
import ni.edu.inventarioacademico.viewmodel.InventarioViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = InventarioDatabase.getDatabase(this)
        val repository = InventarioRepository(database.inventarioDao())

        setContent {
            InventarioAcademicoTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val viewModel: InventarioViewModel = viewModel(
                        factory = InventarioViewModel.Factory(repository)
                    )

                    // Aquí lanzamos el gestor de navegación en lugar de solo el Dashboard
                    AppNavigation(viewModel = viewModel)
                }
            }
        }
    }
}