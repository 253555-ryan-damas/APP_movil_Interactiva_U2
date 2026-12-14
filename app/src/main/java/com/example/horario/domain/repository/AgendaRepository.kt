package com.example.horario.domain.repository

import com.example.horario.domain.model.Actividad
import com.example.horario.domain.model.Clase
import com.example.horario.domain.model.Tarea
import kotlinx.coroutines.flow.Flow

interface AgendaRepository {
    val clasesFlow: Flow<List<Clase>>
    val tareasFlow: Flow<List<Tarea>>
    val actividadesFlow: Flow<List<Actividad>>

    suspend fun guardarClases(listaActualizada: List<Clase>)
    suspend fun guardarTareas(listaActualizada: List<Tarea>)
    suspend fun guardarActividades(listaActualizada: List<Actividad>)
}
