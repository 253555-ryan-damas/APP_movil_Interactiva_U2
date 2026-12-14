package com.example.horario.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.horario.domain.model.Actividad
import com.example.horario.domain.model.Clase
import com.example.horario.domain.model.Tarea
import com.example.horario.domain.repository.AgendaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AgendaUiState(
    val clases: List<Clase> = emptyList(),
    val tareas: List<Tarea> = emptyList(),
    val actividades: List<Actividad> = emptyList()
)

class AgendaViewModel(private val repository: AgendaRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(AgendaUiState())
    val uiState: StateFlow<AgendaUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                repository.clasesFlow,
                repository.tareasFlow,
                repository.actividadesFlow
            ) { clases, tareas, actividades ->
                AgendaUiState(
                    clases = clases,
                    tareas = tareas,
                    actividades = actividades
                )
            }.collect { nuevoEstado ->
                _uiState.value = nuevoEstado
            }
        }
    }

    fun agregarClase(nombre: String, dia: String, hora: String, profesor: String, aula: String) {
        val nuevaClase = Clase(
            nombreMateria = nombre.trim(),
            dia = dia.trim(),
            hora = hora.trim(),
            profesor = profesor.trim(),
            aula = aula.trim()
        )
        val listaActual = _uiState.value.clases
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
        val listaActual = _uiState.value.tareas
        viewModelScope.launch {
            repository.guardarTareas(listaActual + nuevaTarea)
        }
    }

    fun agregarActividad(titulo: String, hora: String, duracion: String, detalles: String) {
        val nuevaActividad = Actividad(
            titulo = titulo.trim(),
            hora = hora.trim(),
            duracion = duracion.trim(),
            detalles = detalles.trim()
        )
        val listaActual = _uiState.value.actividades
        viewModelScope.launch {
            repository.guardarActividades(listaActual + nuevaActividad)
        }
    }

    fun eliminarClase(id: String) {
        val listaActualizada = _uiState.value.clases.filter { it.id != id }
        viewModelScope.launch {
            repository.guardarClases(listaActualizada)
        }
    }

    fun eliminarTarea(id: String) {
        val listaActualizada = _uiState.value.tareas.filter { it.id != id }
        viewModelScope.launch {
            repository.guardarTareas(listaActualizada)
        }
    }

    fun eliminarActividad(id: String) {
        val listaActualizada = _uiState.value.actividades.filter { it.id != id }
        viewModelScope.launch {
            repository.guardarActividades(listaActualizada)
        }
    }
}
