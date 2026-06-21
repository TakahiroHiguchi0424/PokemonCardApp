package org.example.project.model

data class Card(
    val id: String,
    val name: String,
    val hp: String?,
    val rarity: String?,
    val imageSmall: String?,
    val imageLarge: String?,
    val types: List<String>,
    val setName: String?,
    val attacks: List<Attack>
)

data class Attack(
    val name: String?,
    val text: String?,
    val damage: String?
)