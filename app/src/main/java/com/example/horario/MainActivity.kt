package com.example.horario

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.horario.di.AppContainer
import com.example.horario.presentation.screens.AppAgendaPrincipal
import com.example.horario.presentation.viewmodels.AgendaViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val appContainer = AppContainer(applicationContext)

        setContent {
            MaterialTheme {
                val viewModel: AgendaViewModel = viewModel(factory = appContainer.agendaViewModelFactory)
                AppAgendaPrincipal(viewModel)
            }
        }
    }
}
