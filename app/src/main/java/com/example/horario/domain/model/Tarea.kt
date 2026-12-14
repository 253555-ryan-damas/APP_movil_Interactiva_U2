package com.example.horario.domain.model

import java.util.UUID

// Modelo para las TAREAS
data class Tarea(
    val id: String = UUID.randomUUID().toString(),
    val materiaAsociada: String,
    val descripcion: String,
    val fechaHora: String,
    val estaEntregada: Boolean = false
)
