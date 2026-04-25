package com.owgod.personasapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.owgod.personasapp.ui.screens.detail.PersonaDetailScreen
import com.owgod.personasapp.ui.screens.form.PersonaFormScreen
import com.owgod.personasapp.ui.screens.list.PersonaListScreen
import com.owgod.personasapp.viewmodel.PersonaViewModel

@Composable
fun PersonasNavHost(
    navController: NavHostController,
    viewModel: PersonaViewModel
) {
    NavHost(
        navController = navController,
        startDestination = NavRoutes.PersonaList.route
    ) {
        composable(NavRoutes.PersonaList.route) {
            PersonaListScreen(
                viewModel = viewModel,
                onAddPersona = {
                    viewModel.resetForm()
                    navController.navigate(NavRoutes.PersonaForm.createRoute())
                },
                onPersonaClick = { personaId ->
                    navController.navigate(NavRoutes.PersonaDetail.createRoute(personaId))
                },
                onEditPersona = { personaId ->
                    viewModel.resetForm()
                    navController.navigate(NavRoutes.PersonaForm.createRoute(personaId))
                }
            )
        }

        composable(
            route = NavRoutes.PersonaForm.route,
            arguments = listOf(
                navArgument("personaId") {
                    type = NavType.LongType
                    defaultValue = -1L
                }
            )
        ) { backStackEntry ->
            val personaId = backStackEntry.arguments?.getLong("personaId") ?: -1L
            PersonaFormScreen(
                viewModel = viewModel,
                personaId = if (personaId > 0) personaId else null,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = NavRoutes.PersonaDetail.route,
            arguments = listOf(
                navArgument("personaId") {
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->
            val personaId = backStackEntry.arguments?.getLong("personaId") ?: return@composable
            PersonaDetailScreen(
                viewModel = viewModel,
                personaId = personaId,
                onNavigateBack = { navController.popBackStack() },
                onEditPersona = { id ->
                    viewModel.resetForm()
                    navController.navigate(NavRoutes.PersonaForm.createRoute(id))
                }
            )
        }
    }
}
