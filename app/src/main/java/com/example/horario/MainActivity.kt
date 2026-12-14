package com.example.horario

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Preparamos el repositorio y la fábrica (Dependency Injection manual)
        val repository = AgendaRepository(applicationContext)
        val factory = AgendaViewModelFactory(repository)

        setContent {
            MaterialTheme {
                // 2. Usamos la fábrica para obtener nuestro cerebro
                val viewModel: AgendaViewModel = viewModel(factory = factory)

                // 3. Lanzamos la Interfaz de Usuario
                AppAgendaPrincipal(viewModel)
            }
        }
    }
}