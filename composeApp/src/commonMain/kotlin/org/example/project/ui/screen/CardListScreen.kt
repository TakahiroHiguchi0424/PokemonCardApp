package org.example.project.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import org.example.project.model.Card as CardModel
import org.example.project.ui.state.UiState
import org.example.project.ui.viewmodel.CardViewModel

@Composable
fun CardListScreen(
    viewModel: CardViewModel,
    onCardClick: (String) -> Unit
) {
    val state by viewModel.cardListState.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        SearchBarSection(
            initialKeyword = viewModel.currentKeyword,
            onSearch = { keyword ->
                if (keyword.isBlank()) {
                    viewModel.loadInitialCards()
                } else {
                    viewModel.searchCards(keyword)
                }
            }
        )

        when (val s = state) {
            UiState.Idle -> {
                Text(
                    text = "Loading...",
                    modifier = Modifier.padding(16.dp)
                )
            }

            UiState.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.padding(16.dp)
                )
            }

            is UiState.Error -> {
                Text(
                    text = "Error: ${s.message}",
                    modifier = Modifier.padding(16.dp)
                )
            }

            is UiState.Success -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(s.data) { card ->
                        CardItem(
                            card = card,
                            onClick = { onCardClick(card.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CardItem(
    card: CardModel,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            AsyncImage(
                model = card.imageSmall,
                contentDescription = card.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = card.name,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "HP: ${card.hp ?: "-"}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Rare: ${card.rarity ?: "-"}",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}