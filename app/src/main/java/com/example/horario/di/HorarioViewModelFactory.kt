package com.example.horario.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.horario.domain.repository.HorarioRepository
import com.example.horario.presentation.viewmodels.HorarioViewModel

class HorarioViewModelFactory(private val repository: HorarioRepository) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HorarioViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HorarioViewModel(repository) as T
        }
        throw IllegalArgumentException("Clase ViewModel desconocida: ${modelClass.name}")
    }
}
