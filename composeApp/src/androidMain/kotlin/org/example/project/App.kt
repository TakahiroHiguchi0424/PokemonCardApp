package org.example.project

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import org.example.project.di.AppContainer
import org.example.project.ui.navigation.Screen
import org.example.project.ui.screen.CardDetailScreen
import org.example.project.ui.screen.CardListScreen
import org.example.project.ui.screen.TitleScreen
import org.example.project.ui.viewmodel.CardViewModel

@Composable
fun App(
    appContainer: AppContainer
) {
    val viewModel = remember(appContainer) {
        CardViewModel(appContainer.cardRepository)
    }

    var currentScreen by remember { mutableStateOf<Screen>(Screen.Title) }

    LaunchedEffect(Unit) {
        viewModel.loadInitialCards()
    }

    MaterialTheme {
        when (val screen = currentScreen) {
            Screen.Title -> {
                TitleScreen(
                    onStart = {
                        currentScreen = Screen.List
                    }
                )
            }

            Screen.List -> {
                CardListScreen(
                    viewModel = viewModel,
                    onCardClick = { cardId ->
                        currentScreen = Screen.Detail(cardId)
                    }
                )
            }

            is Screen.Detail -> {
                CardDetailScreen(
                    cardId = screen.cardId,
                    viewModel = viewModel,
                    onBack = {
                        currentScreen = Screen.List
                    }
                )
            }
        }
    }
}