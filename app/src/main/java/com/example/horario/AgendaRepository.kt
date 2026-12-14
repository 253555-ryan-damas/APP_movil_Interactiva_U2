package com.example.horario

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
private val Context.dataStore by preferencesDataStore(name = "agenda_prefs")

class AgendaRepository (private val context: Context){
    companion object {
        val CLASES_KEY = stringPreferencesKey("clases_key")
        val TAREAS_KEY = stringPreferencesKey("tareas_key")
        val ACTIVIDADES_KEY = stringPreferencesKey("actividades_key")
    }

    private val gson = Gson()
    //lectura de Datos
    val clasesFlow: Flow<List<Clase>> = context.dataStore.data.map { pref ->
        val json = pref[CLASES_KEY]
        if (json.isNullOrEmpty()) emptyList() else gson.fromJson(json, object : TypeToken<List<Clase>>() {}.type)
    }

    val tareasFlow: Flow<List<Tarea>> = context.dataStore.data.map { pref ->
        val json = pref[TAREAS_KEY]
        if (json.isNullOrEmpty()) emptyList() else gson.fromJson(json, object : TypeToken<List<Tarea>>() {}.type)
    }

    val actividadesFlow: Flow<List<Actividad>> = context.dataStore.data.map { pref ->
        val json = pref[ACTIVIDADES_KEY]
        if (json.isNullOrEmpty()) emptyList() else gson.fromJson(json, object : TypeToken<List<Actividad>>() {}.type)
    }

   // Escritura

    suspend fun guardarClases(listaActualizada: List<Clase>) {
        context.dataStore.edit { pref -> pref[CLASES_KEY] = gson.toJson(listaActualizada) }
    }

    suspend fun guardarTareas(listaActualizada: List<Tarea>) {
        context.dataStore.edit { pref -> pref[TAREAS_KEY] = gson.toJson(listaActualizada) }
    }

    suspend fun guardarActividades(listaActualizada: List<Actividad>) {
        context.dataStore.edit { pref -> pref[ACTIVIDADES_KEY] = gson.toJson(listaActualizada) }
    }
}