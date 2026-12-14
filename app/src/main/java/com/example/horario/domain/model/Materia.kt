package com.example.horario.domain.model

import java.util.UUID

// Modelo de datos inmutable (Data Class)
data class Materia(
    val id: String = UUID.randomUUID().toString(),
    val nombre: String,
    val dia: String,
    val hora: String,
    val salon: String
)

object DataSourceSemilla {
    val listaInicial = listOf(
        Materia(nombre = "Desarrollo de Apps Móviles", dia = "Lunes", hora = "08:00 - 10:00", salon = "Laboratorio 3"),
        Materia(nombre = "Bases de Datos Avanzadas", dia = "Martes", hora = "10:00 - 12:00", salon = "Aula 201"),
        Materia(nombre = "Sistemas Operativos", dia = "Miércoles", hora = "08:00 - 10:00", salon = "Laboratorio 1"),
        Materia(nombre = "Ingeniería de Software", dia = "Jueves", hora = "12:00 - 14:00", salon = "Aula 105")
    )
}
