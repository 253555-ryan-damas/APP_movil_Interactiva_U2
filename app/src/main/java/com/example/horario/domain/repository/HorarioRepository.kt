package com.example.horario.domain.repository

import com.example.horario.domain.model.Materia
import kotlinx.coroutines.flow.Flow

interface HorarioRepository {
    val materiasFlow: Flow<List<Materia>>

    suspend fun agregarMateria(nuevaMateria: Materia, listaActual: List<Materia>)
}
