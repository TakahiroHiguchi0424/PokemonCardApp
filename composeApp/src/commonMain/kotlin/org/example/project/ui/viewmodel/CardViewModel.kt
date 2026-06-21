package org.example.project.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.example.project.model.Card
import org.example.project.repository.CardRepository
import org.example.project.ui.state.UiState

class CardViewModel(
    private val repository: CardRepository
) : ViewModel() {

    private val _cardListState = MutableStateFlow<UiState<List<Card>>>(UiState.Idle)
    val cardListState: StateFlow<UiState<List<Card>>> = _cardListState

    private val _detailState = MutableStateFlow<UiState<Card>>(UiState.Idle)
    val detailState: StateFlow<UiState<Card>> = _detailState

    var currentKeyword: String = ""
        private set

    fun loadInitialCards() {
        viewModelScope.launch {
            _cardListState.value = UiState.Loading
            runCatching {
                repository.getCards()
            }.onSuccess {
                _cardListState.value = UiState.Success(it)
            }.onFailure {
                it.printStackTrace()
                _cardListState.value = UiState.Error(it.message ?: "Failed to load cards")
            }
        }
    }

    fun searchCards(keyword: String) {
        currentKeyword = keyword
        viewModelScope.launch {
            _cardListState.value = UiState.Loading
            runCatching {
                repository.searchCards(keyword)
            }.onSuccess {
                _cardListState.value = UiState.Success(it)
            }.onFailure {
                it.printStackTrace()
                _cardListState.value = UiState.Error(it.message ?: "Search failed")
            }
        }
    }

    fun loadCardDetail(id: String) {
        viewModelScope.launch {
            _detailState.value = UiState.Loading
            runCatching {
                repository.getCardDetail(id)
            }.onSuccess {
                _detailState.value = UiState.Success(it)
            }.onFailure {
                it.printStackTrace()
                _detailState.value = UiState.Error(it.message ?: "Failed to load detail")
            }
        }
    }
}