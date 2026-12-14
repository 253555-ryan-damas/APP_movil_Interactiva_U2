package com.example.horario

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// AHORA RECIBE EL REPOSITORIO DESDE AFUERA (Inyección de dependencias)
class AgendaViewModel(private val repository: AgendaRepository) : ViewModel() {

    // Todo lo demás se queda EXACTAMENTE IGUAL.
    // Tus StateFlow y tus funciones agregarClase, agregarTarea, etc., no se tocan.

    val clasesState: StateFlow<List<Clase>> = repository.clasesFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val tareasState: StateFlow<List<Tarea>> = repository.tareasFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val actividadesState: StateFlow<List<Actividad>> = repository.actividadesFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun agregarClase(nombre: String, dia: String, hora: String, profesor: String, aula: String) {
        val nuevaClase = Clase(
            nombreMateria = nombre.trim(),
            dia = dia.trim(),
            hora = hora.trim(),
            profesor = profesor.trim(),
            aula = aula.trim()
        )
        val listaActual = clasesState.value
        viewModelScope.launch {
            repository.guardarClases(listaActual + nuevaClase)
        }
    }
    fun agregarTarea(materia: String, descripcion: String, fechaHora: String) {
        val nuevaTarea = Tarea(
            materiaAsociada = materia.trim(),
            descripcion = descripcion.trim(),
            fechaHora = fechaHora.trim()
        )
        viewModelScope.launch {
            repository.guardarTareas(tareasState.value + nuevaTarea)
        }
    }

    fun agregarActividad(titulo: String, hora: String, duracion: String, detalles: String) {
        val nuevaActividad = Actividad(
            titulo = titulo.trim(),
            hora = hora.trim(),
            duracion = duracion.trim(),
            detalles = detalles.trim()
        )
        viewModelScope.launch {
            repository.guardarActividades(actividadesState.value + nuevaActividad)
        }
    }

    // Función para eliminar
    fun eliminarClase(id: String) {

        val listaActual = clasesState.value
        val listaActualizada = listaActual.filter { it.id != id }

        viewModelScope.launch {
            repository.guardarClases(listaActualizada)
        }
    }

    fun eliminarTarea(id: String) {
        val listaActual = tareasState.value
        viewModelScope.launch {
            repository.guardarTareas(listaActual.filter { it.id != id })
        }
    }

    fun eliminarActividad(id: String) {
        val listaActual = actividadesState.value
        viewModelScope.launch {
            repository.guardarActividades(listaActual.filter { it.id != id })
        }
    }


}