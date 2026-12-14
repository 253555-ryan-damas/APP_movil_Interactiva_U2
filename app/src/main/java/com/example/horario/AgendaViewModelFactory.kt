package com.example.horario

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

// LA FÁBRICA: Su único trabajo es ensamblar el ViewModel con sus dependencias
class AgendaViewModelFactory(private val repository: AgendaRepository) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        // Verifica si la clase que intentamos crear es nuestro AgendaViewModel
        if (modelClass.isAssignableFrom(AgendaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            // Construye y retorna el ViewModel inyectándole el repositorio
            return AgendaViewModel(repository) as T
        }
        throw IllegalArgumentException("Clase ViewModel desconocida")
    }
}