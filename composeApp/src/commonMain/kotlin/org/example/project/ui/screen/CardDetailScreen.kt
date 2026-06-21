package org.example.project.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import org.example.project.model.Card
import org.example.project.ui.state.UiState
import org.example.project.ui.viewmodel.CardViewModel

@Composable
fun CardDetailScreen(
    cardId: String,
    viewModel: CardViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.detailState.collectAsState()

    LaunchedEffect(cardId) {
        viewModel.loadCardDetail(cardId)
    }

    when (val s = state) {
        UiState.Idle, UiState.Loading -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is UiState.Error -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Button(onClick = onBack) {
                    Text("戻る")
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text("Error: ${s.message}")
            }
        }

        is UiState.Success -> {
            DetailContent(
                card = s.data,
                onBack = onBack
            )
        }
    }
}

@Composable
private fun DetailContent(
    card: Card,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Button(onClick = onBack) {
            Text("戻る")
        }

        Spacer(modifier = Modifier.height(16.dp))

        AsyncImage(
            model = card.imageLarge,
            contentDescription = card.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(420.dp),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(card.name, style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Text("HP: ${card.hp ?: "-"}")
        Text("Rarity: ${card.rarity ?: "-"}")
        Text("Types: ${card.types.joinToString().ifBlank { "-" }}")
        Text("Set: ${card.setName ?: "-"}")

        Spacer(modifier = Modifier.height(16.dp))
        Text("Attacks", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))

        if (card.attacks.isEmpty()) {
            Text("-")
        } else {
            card.attacks.forEach { attack ->
                Text("Name: ${attack.name ?: "-"}")
                Text("Damage: ${attack.damage ?: "-"}")
                Text("Text: ${attack.text ?: "-"}")
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}