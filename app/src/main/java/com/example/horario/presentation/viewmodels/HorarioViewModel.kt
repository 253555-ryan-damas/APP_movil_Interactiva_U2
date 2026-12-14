package com.example.horario.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.horario.domain.model.DataSourceSemilla
import com.example.horario.domain.model.Materia
import com.example.horario.domain.repository.HorarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HorarioUiState(
    val materias: List<Materia> = DataSourceSemilla.listaInicial
)

class HorarioViewModel(private val repository: HorarioRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(HorarioUiState())
    val uiState: StateFlow<HorarioUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.materiasFlow.collect { materias ->
                _uiState.value = HorarioUiState(materias = materias)
            }
        }
    }

    fun agregarMateria(nombre: String, dia: String, hora: String, salon: String) {
        if (nombre.isNotBlank() && dia.isNotBlank() && hora.isNotBlank() && salon.isNotBlank()) {
            val nuevaMateria = Materia(
                nombre = nombre.trim(),
                dia = dia.trim(),
                hora = hora.trim(),
                salon = salon.trim()
            )
            viewModelScope.launch {
                repository.agregarMateria(nuevaMateria, _uiState.value.materias)
            }
        }
    }
}
