package com.example.horario

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material.icons.filled.Delete


// Rutas de navegación
enum class RutaPantalla {
    HORARIO, TAREAS, ACTIVIDADES
}

// 1. EL ANDAMIO PRINCIPAL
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

// 2. PANTALLA DE HORARIO (Aquí va todo tu formulario y lista)
@Composable
fun PantallaHorario(viewModel: AgendaViewModel) {
    val listaClases by viewModel.clasesState.collectAsState()
    var nombreMateria by remember { mutableStateOf("") }
    var dia by remember { mutableStateOf("") }
    var hora by remember { mutableStateOf("") }
    var profesor by remember { mutableStateOf("") }
    var aula by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        // Formulario...
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("REGISTRAR MATERIA", fontWeight = FontWeight.Bold, color = Color.Gray, fontSize = 12.sp)
                OutlinedTextField(value = nombreMateria, onValueChange = { nombreMateria = it }, label = { Text("Ej. Matemáticas") }, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = dia, onValueChange = { dia = it }, label = { Text("Día") }, modifier = Modifier.weight(1f))
                    OutlinedTextField(value = hora, onValueChange = { hora = it }, label = { Text("Hora") }, modifier = Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = profesor, onValueChange = { profesor = it }, label = { Text("Profesor") }, modifier = Modifier.weight(1f))
                    OutlinedTextField(value = aula, onValueChange = { aula = it }, label = { Text("Aula") }, modifier = Modifier.weight(1f))
                }
                Button(
                    onClick = {
                        viewModel.agregarClase(nombreMateria, dia, hora, profesor, aula)
                        nombreMateria = ""; dia = ""; hora = ""; profesor = ""; aula = ""
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF006064))
                ) { Text("Agregar materia") }
            }
        }

        Text("Mi horario", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            items(listaClases) { clase ->
                // AHORA LE PASAMOS LA ORDEN DE ELIMINAR AL COMPONENTE
                ItemClaseCard(
                    clase = clase,
                    onEliminar = { viewModel.eliminarClase(clase.id) }
                )
            }
        }
    }
}

// 3. COMPONENTE REUTILIZABLE
@Composable
fun ItemClaseCard(clase: Clase, onEliminar: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier.size(40.dp).background(Color(0xFFE0F7FA), shape = CircleShape), contentAlignment = Alignment.Center) {
                Text(text = if (clase.nombreMateria.isNotEmpty()) clase.nombreMateria.first().toString().uppercase() else "?", color = Color(0xFF00838F), fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = clase.nombreMateria, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = "Prof. ${clase.profesor} • ${clase.aula}", fontSize = 14.sp, color = Color.Gray)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(text = clase.hora, fontWeight = FontWeight.Bold, color = Color(0xFF00838F))
                Text(text = clase.dia, fontSize = 12.sp, color = Color.Gray)
            }

            // EL NUEVO BOTÓN DE ELIMINAR
            IconButton(onClick = onEliminar) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Borrar clase",
                    tint = Color(0xFFD32F2F) // Color rojo
                )
            }
        }
    }
}

// ==========================================
// SECCIÓN 2: TAREAS
// ==========================================
@Composable
fun PantallaTareas(viewModel: AgendaViewModel) {
    val listaTareas by viewModel.tareasState.collectAsState()

    var materia by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var fechaHora by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("AGREGAR TAREA", fontWeight = FontWeight.Bold, color = Color.Gray, fontSize = 12.sp)
                OutlinedTextField(value = materia, onValueChange = { materia = it }, label = { Text("Materia (Ej. Matemáticas)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = descripcion, onValueChange = { descripcion = it }, label = { Text("Descripción") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = fechaHora, onValueChange = { fechaHora = it }, label = { Text("Fecha y Hora (Ej. Hoy, 18:00)") }, modifier = Modifier.fillMaxWidth())

                Button(
                    onClick = {
                        viewModel.agregarTarea(materia, descripcion, fechaHora)
                        materia = ""; descripcion = ""; fechaHora = ""
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE64A19)) // Naranja para distinguir tareas
                ) { Text("Guardar Tarea") }
            }
        }

        Text("Mis Tareas", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            items(listaTareas) { tarea ->
                ItemTareaCard(tarea = tarea, onEliminar = { viewModel.eliminarTarea(tarea.id) })
            }
        }
    }
}

@Composable
fun ItemTareaCard(tarea: Tarea, onEliminar: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = tarea.materiaAsociada, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFFE64A19))
                Text(text = tarea.descripcion, fontSize = 14.sp)
                Text(text = "Entrega: ${tarea.fechaHora}", fontSize = 12.sp, color = Color.Gray)
            }
            IconButton(onClick = onEliminar) {
                Icon(imageVector = Icons.Default.Delete, contentDescription = "Borrar tarea", tint = Color.LightGray)
            }
        }
    }
}

// ==========================================
// SECCIÓN 3: ACTIVIDADES (RUTINA 24/7)
// ==========================================
@Composable
fun PantallaActividades(viewModel: AgendaViewModel) {
    val listaActividades by viewModel.actividadesState.collectAsState()

    var titulo by remember { mutableStateOf("") }
    var hora by remember { mutableStateOf("") }
    var duracion by remember { mutableStateOf("") }
    var detalles by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("AGREGAR ACTIVIDAD / NEGOCIO", fontWeight = FontWeight.Bold, color = Color.Gray, fontSize = 12.sp)
                OutlinedTextField(value = titulo, onValueChange = { titulo = it }, label = { Text("Actividad (Ej. Lavandería)") }, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = hora, onValueChange = { hora = it }, label = { Text("Hora") }, modifier = Modifier.weight(1f))
                    OutlinedTextField(value = duracion, onValueChange = { duracion = it }, label = { Text("Duración") }, modifier = Modifier.weight(1f))
                }
                OutlinedTextField(value = detalles, onValueChange = { detalles = it }, label = { Text("Detalles o notas") }, modifier = Modifier.fillMaxWidth())

                Button(
                    onClick = {
                        viewModel.agregarActividad(titulo, hora, duracion, detalles)
                        titulo = ""; hora = ""; duracion = ""; detalles = ""
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF388E3C)) // Verde para rutinas
                ) { Text("Guardar Actividad") }
            }
        }

        Text("Mi Rutina", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            items(listaActividades) { actividad ->
                ItemActividadCard(actividad = actividad, onEliminar = { viewModel.eliminarActividad(actividad.id) })
            }
        }
    }
}

@Composable
fun ItemActividadCard(actividad: Actividad, onEliminar: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = actividad.titulo, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF388E3C))
                Text(text = "Hora: ${actividad.hora} | Duración: ${actividad.duracion}", fontSize = 13.sp, color = Color.DarkGray)
                if (actividad.detalles.isNotBlank()) {
                    Text(text = actividad.detalles, fontSize = 12.sp, color = Color.Gray)
                }
            }
            IconButton(onClick = onEliminar) {
                Icon(imageVector = Icons.Default.Delete, contentDescription = "Borrar actividad", tint = Color.LightGray)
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

                    // Tarjeta de ejemplo con la acción de eliminar vacía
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