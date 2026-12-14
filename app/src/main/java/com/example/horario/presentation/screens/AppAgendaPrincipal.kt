package com.example.horario.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.horario.domain.model.Clase
import com.example.horario.presentation.components.ItemClaseCard
import com.example.horario.presentation.viewmodels.AgendaViewModel

enum class RutaPantalla {
    HORARIO, TAREAS, ACTIVIDADES
}

@Composable
fun AppAgendaPrincipal(viewModel: AgendaViewModel) {
    var pantallaActual by remember { mutableStateOf(RutaPantalla.HORARIO) }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color(0xFFF0F4F8)) {
                NavigationBarItem(
                    selected = pantallaActual == RutaPantalla.HORARIO,
                    onClick = { pantallaActual = RutaPantalla.HORARIO },
                    icon = { Icon(Icons.Default.DateRange, contentDescription = "Horario") },
                    label = { Text("Horario") }
                )
                NavigationBarItem(
                    selected = pantallaActual == RutaPantalla.TAREAS,
                    onClick = { pantallaActual = RutaPantalla.TAREAS },
                    icon = { Icon(Icons.Default.CheckCircle, contentDescription = "Tareas") },
                    label = { Text("Tareas") }
                )
                NavigationBarItem(
                    selected = pantallaActual == RutaPantalla.ACTIVIDADES,
                    onClick = { pantallaActual = RutaPantalla.ACTIVIDADES },
                    icon = { Icon(Icons.Default.List, contentDescription = "Actividades") },
                    label = { Text("Actividades") }
                )
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            when (pantallaActual) {
                RutaPantalla.HORARIO -> PantallaHorario(viewModel)
                RutaPantalla.TAREAS -> PantallaTareas(viewModel)
                RutaPantalla.ACTIVIDADES -> PantallaActividades(viewModel)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppAgendaPreview() {
    MaterialTheme {
        var pantallaActual by remember { mutableStateOf(RutaPantalla.HORARIO) }

        Scaffold(
            bottomBar = {
                NavigationBar(containerColor = Color(0xFFF0F4F8)) {
                    NavigationBarItem(
                        selected = pantallaActual == RutaPantalla.HORARIO,
                        onClick = { pantallaActual = RutaPantalla.HORARIO },
                        icon = { Icon(Icons.Default.DateRange, contentDescription = "Horario") },
                        label = { Text("Horario") }
                    )
                    NavigationBarItem(
                        selected = pantallaActual == RutaPantalla.TAREAS,
                        onClick = { pantallaActual = RutaPantalla.TAREAS },
                        icon = { Icon(Icons.Default.CheckCircle, contentDescription = "Tareas") },
                        label = { Text("Tareas") }
                    )
                    NavigationBarItem(
                        selected = pantallaActual == RutaPantalla.ACTIVIDADES,
                        onClick = { pantallaActual = RutaPantalla.ACTIVIDADES },
                        icon = { Icon(Icons.Default.List, contentDescription = "Actividades") },
                        label = { Text("Actividades") }
                    )
                }
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text("Mi horario (Vista Previa)", fontWeight = FontWeight.Bold, fontSize = 18.sp)

                    ItemClaseCard(
                        clase = Clase(
                            nombreMateria = "Matemáticas",
                            dia = "Lunes",
                            hora = "08:00",
                            profesor = "Laura Gómez",
                            aula = "Aula B-204"
                        ),
                        onEliminar = {}
                    )
                }
            }
        }
    }
}
