package com.example.horario

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Extensión para inicializar DataStore en el contexto de la aplicación
private val Context.dataStore by preferencesDataStore(name = "horario_prefs")

class HorarioRepository(private val context: Context) {

    companion object {
        val MATERIAS_KEY = stringPreferencesKey("materias_key")
    }

    private val gson = Gson()

    // Expone las materias de manera reactiva (Flow)
    val materiasFlow: Flow<List<Materia>> = context.dataStore.data
        .map { preferences ->
            val jsonString = preferences[MATERIAS_KEY]
            if (jsonString.isNullOrEmpty()) {
                // Si no hay datos guardados por el usuario, devolvemos la lista semilla inicial
                DataSourceSemilla.listaInicial
            }
            else {
                val type = object : TypeToken<List<Materia>>() {}.type
                gson.fromJson<List<Materia>>(jsonString, type) ?: DataSourceSemilla.listaInicial
            }
        }

    suspend fun agregarMateria(nuevaMateria: Materia, listaActual: List<Materia>) {
        val listaActualizada = listaActual + nuevaMateria
        val jsonString = gson.toJson(listaActualizada)
        context.dataStore.edit { preferences ->
            preferences[MATERIAS_KEY] = jsonString
        }
    }
}