package com.example.horario

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HorarioViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = HorarioRepository(application)

    val listaMaterias: StateFlow<List<Materia>> = repository.materiasFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DataSourceSemilla.listaInicial
        )

    // Función de negocio para agregar una nueva materia validando que no vayan vacíos
    fun agregarMateria(nombre: String, dia: String, hora: String, salon: String) {
        if (nombre.isNotBlank() && dia.isNotBlank() && hora.isNotBlank() && salon.isNotBlank()) {
            val nuevaMateria = Materia(
                nombre = nombre.trim(),
                dia = dia.trim(),
                hora = hora.trim(),
                salon = salon.trim()
            )
            viewModelScope.launch {
                repository.agregarMateria(nuevaMateria, listaMaterias.value)
            }
        }
    }
}