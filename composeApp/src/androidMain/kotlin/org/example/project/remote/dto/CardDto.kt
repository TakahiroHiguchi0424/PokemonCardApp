package org.example.project.remote.dto

data class CardListResponseDto(
    val data: List<CardDto>
)

data class SingleCardResponseDto(
    val data: CardDto
)

data class CardDto(
    val id: String,
    val name: String,
    val hp: String?,
    val rarity: String?,
    val images: ImagesDto?,
    val types: List<String>?,
    val attacks: List<AttackDto>?,
    val set: SetDto?
)

data class ImagesDto(
    val small: String?,
    val large: String?
)

data class AttackDto(
    val name: String?,
    val text: String?,
    val damage: String?
)

data class SetDto(
    val name: String?
)