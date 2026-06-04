package ni.edu.inventarioacademico.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import ni.edu.inventarioacademico.data.Equipo
import ni.edu.inventarioacademico.repository.InventarioRepository

class InventarioViewModel(private val repository: InventarioRepository) : ViewModel() {

    // 1. Exponemos los datos a la Interfaz Gráfica (UI)
    // stateIn convierte el Flow de Room en un estado reactivo que Jetpack Compose puede observar
    val equiposList: StateFlow<List<Equipo>> = repository.todosLosEquipos
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val totalEquipos: StateFlow<Int> = repository.totalEquipos
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val disponiblesCount: StateFlow<Int> = repository.equiposDisponibles
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    // 2. Funciones que la interfaz llamará al presionar botones
    fun guardarEquipo(nombre: String, categoria: String, marca: String, numSerie: String) {
        viewModelScope.launch {
            val nuevoEquipo = Equipo(
                nombre = nombre,
                categoria = categoria,
                marca = marca,
                numeroSerie = numSerie
            )
            repository.agregarEquipo(nuevoEquipo)
        }
    }

    fun eliminarEquipo(equipo: Equipo) {
        viewModelScope.launch { repository.eliminarEquipo(equipo) }
    }

    // 3. Un "Factory" necesario para poder inyectar el repositorio al crear el ViewModel
    class Factory(private val repository: InventarioRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(InventarioViewModel::class.java)) {
                return InventarioViewModel(repository) as T
            }
            throw IllegalArgumentException("ViewModel Desconocido")
        }
    }
}