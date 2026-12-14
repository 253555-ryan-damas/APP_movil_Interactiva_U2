package com.example.horario.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.horario.domain.model.DataSourceSemilla
import com.example.horario.domain.model.Materia
import com.example.horario.domain.repository.HorarioRepository
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.horarioDataStore by preferencesDataStore(name = "horario_prefs")

class HorarioRepositoryImpl(private val context: Context) : HorarioRepository {

    companion object {
        val MATERIAS_KEY = stringPreferencesKey("materias_key")
    }

    private val gson = Gson()

    override val materiasFlow: Flow<List<Materia>> = context.horarioDataStore.data
        .map { preferences ->
            val jsonString = preferences[MATERIAS_KEY]
            if (jsonString.isNullOrEmpty()) {
                DataSourceSemilla.listaInicial
            } else {
                val type = object : TypeToken<List<Materia>>() {}.type
                gson.fromJson<List<Materia>>(jsonString, type) ?: DataSourceSemilla.listaInicial
            }
        }

    override suspend fun agregarMateria(nuevaMateria: Materia, listaActual: List<Materia>) {
        val listaActualizada = listaActual + nuevaMateria
        val jsonString = gson.toJson(listaActualizada)
        context.horarioDataStore.edit { preferences ->
            preferences[MATERIAS_KEY] = jsonString
        }
    }
}
