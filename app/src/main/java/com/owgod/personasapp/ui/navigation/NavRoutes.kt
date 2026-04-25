package com.owgod.personasapp.ui.navigation

sealed class NavRoutes(val route: String) {
    data object PersonaList : NavRoutes("persona_list")
    data object PersonaForm : NavRoutes("persona_form?personaId={personaId}") {
        fun createRoute(personaId: Long? = null): String {
            return if (personaId != null) "persona_form?personaId=$personaId"
            else "persona_form"
        }
    }
    data object PersonaDetail : NavRoutes("persona_detail/{personaId}") {
        fun createRoute(personaId: Long): String = "persona_detail/$personaId"
    }
}
