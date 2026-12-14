package com.example.horario.di

import android.content.Context
import com.example.horario.data.repository.AgendaRepositoryImpl
import com.example.horario.data.repository.HorarioRepositoryImpl
import com.example.horario.domain.repository.AgendaRepository
import com.example.horario.domain.repository.HorarioRepository

/**
 * Contenedor de dependencias manual para centralizar la instanciación
 * de repositorios y fábricas de ViewModels.
 */
class AppContainer(context: Context) {
    private val appContext = context.applicationContext

    val agendaRepository: AgendaRepository by lazy {
        AgendaRepositoryImpl(appContext)
    }

    val horarioRepository: HorarioRepository by lazy {
        HorarioRepositoryImpl(appContext)
    }

    val agendaViewModelFactory: AgendaViewModelFactory by lazy {
        AgendaViewModelFactory(agendaRepository)
    }

    val horarioViewModelFactory: HorarioViewModelFactory by lazy {
        HorarioViewModelFactory(horarioRepository)
    }
}
