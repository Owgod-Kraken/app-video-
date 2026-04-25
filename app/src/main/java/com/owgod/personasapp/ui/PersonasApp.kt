package com.owgod.personasapp.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.owgod.personasapp.PersonasApplication
import com.owgod.personasapp.data.repository.PersonaRepository
import com.owgod.personasapp.ui.navigation.PersonasNavHost
import com.owgod.personasapp.viewmodel.PersonaViewModel

@Composable
fun PersonasApp() {
    val context = LocalContext.current
    val application = context.applicationContext as PersonasApplication
    val repository = PersonaRepository(application.database.personaDao())
    val viewModel: PersonaViewModel = viewModel(
        factory = PersonaViewModel.Factory(repository)
    )
    val navController = rememberNavController()

    PersonasNavHost(
        navController = navController,
        viewModel = viewModel
    )
}
