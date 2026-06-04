package ni.edu.inventarioacademico.repository

import ni.edu.inventarioacademico.data.Equipo
import ni.edu.inventarioacademico.data.InventarioDao
import ni.edu.inventarioacademico.data.Prestamo

class InventarioRepository(private val dao: InventarioDao) {

    // Convertimos las consultas a variables públicas que el ViewModel pueda leer
    val todosLosEquipos = dao.getAllEquipos()
    val totalEquipos = dao.getTotalEquipos()
    val equiposDisponibles = dao.getCountEquiposDisponibles()

    // Funciones "suspendidas" porque operan en la base de datos y no deben bloquear la app
    suspend fun agregarEquipo(equipo: Equipo) = dao.insertEquipo(equipo)
    suspend fun actualizarEquipo(equipo: Equipo) = dao.updateEquipo(equipo)
    suspend fun eliminarEquipo(equipo: Equipo) = dao.deleteEquipo(equipo)

    suspend fun registrarPrestamo(prestamo: Prestamo, equipo: Equipo) {
        // Ejecuta ambas acciones juntas
        dao.insertPrestamo(prestamo)
        dao.updateEquipo(equipo.copy(disponible = false))
    }
}