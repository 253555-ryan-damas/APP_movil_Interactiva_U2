package com.example.horario.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.horario.domain.model.Actividad
import com.example.horario.domain.model.Clase
import com.example.horario.domain.model.Tarea
import com.example.horario.domain.repository.AgendaRepository
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.agendaDataStore by preferencesDataStore(name = "agenda_prefs")

class AgendaRepositoryImpl(private val context: Context) : AgendaRepository {
    companion object {
        val CLASES_KEY = stringPreferencesKey("clases_key")
        val TAREAS_KEY = stringPreferencesKey("tareas_key")
        val ACTIVIDADES_KEY = stringPreferencesKey("actividades_key")
    }

    private val gson = Gson()

    override val clasesFlow: Flow<List<Clase>> = context.agendaDataStore.data.map { pref ->
        val json = pref[CLASES_KEY]
        if (json.isNullOrEmpty()) emptyList()
        else gson.fromJson(json, object : TypeToken<List<Clase>>() {}.type)
    }

    override val tareasFlow: Flow<List<Tarea>> = context.agendaDataStore.data.map { pref ->
        val json = pref[TAREAS_KEY]
        if (json.isNullOrEmpty()) emptyList()
        else gson.fromJson(json, object : TypeToken<List<Tarea>>() {}.type)
    }

    override val actividadesFlow: Flow<List<Actividad>> = context.agendaDataStore.data.map { pref ->
        val json = pref[ACTIVIDADES_KEY]
        if (json.isNullOrEmpty()) emptyList()
        else gson.fromJson(json, object : TypeToken<List<Actividad>>() {}.type)
    }

    override suspend fun guardarClases(listaActualizada: List<Clase>) {
        context.agendaDataStore.edit { pref -> pref[CLASES_KEY] = gson.toJson(listaActualizada) }
    }

    override suspend fun guardarTareas(listaActualizada: List<Tarea>) {
        context.agendaDataStore.edit { pref -> pref[TAREAS_KEY] = gson.toJson(listaActualizada) }
    }

    override suspend fun guardarActividades(listaActualizada: List<Actividad>) {
        context.agendaDataStore.edit { pref -> pref[ACTIVIDADES_KEY] = gson.toJson(listaActualizada) }
    }
}
