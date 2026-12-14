package com.example.horario
import java.util.UUID

// 1. Modelo para el HORARIO ESCOLAR
data class Clase(
    val id: String = UUID.randomUUID().toString(),
    val nombreMateria: String,
    val dia: String,
    val hora: String,
    val profesor: String,
    val aula: String
)

// 2. Modelo para las TAREAS
data class Tarea(
    val id: String = UUID.randomUUID().toString(),
    val materiaAsociada: String,
    val descripcion: String,
    val fechaHora: String,
    val estaEntregada: Boolean = false
)

// 3. Modelo Actividades
data class Actividad(
    val id: String = UUID.randomUUID().toString(),
    val titulo: String,
    val hora: String,
    val duracion: String,
    val detalles: String,
    val estaHecha: Boolean = false
)