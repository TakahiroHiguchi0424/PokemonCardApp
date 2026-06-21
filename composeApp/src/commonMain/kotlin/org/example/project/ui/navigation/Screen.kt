package org.example.project.ui.navigation

sealed class Screen {
    data object List : Screen()
    data class Detail(val cardId: String) : Screen()
}