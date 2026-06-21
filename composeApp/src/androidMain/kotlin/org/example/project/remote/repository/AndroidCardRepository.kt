package org.example.project.remote.repository

import org.example.project.model.Attack
import org.example.project.model.Card
import org.example.project.remote.PokemonTcgApi
import org.example.project.remote.dto.CardDto
import org.example.project.repository.CardRepository

class AndroidCardRepository(
    private val api: PokemonTcgApi
) : CardRepository {

    // 一時的にテストのためコメントアウト
    override suspend fun getCards(page: Int, pageSize: Int): List<Card> {
        return api.getCards(page, pageSize).data.map { it.toModel() }
    }

    // テストコード（テストの時は追加TcgApiのコメントアウトを開放する）
//    override suspend fun getCards(page: Int, pageSize: Int): List<Card> {
//        val body = api.getSets(page, pageSize).string()
//        throw IllegalStateException(body)
//    }

    override suspend fun searchCards(keyword: String, page: Int, pageSize: Int): List<Card> {
        if (keyword.isBlank()) {
            return getCards(page, pageSize)
        }
        val query = "name:$keyword"
        return api.searchCards(query, page, pageSize).data.map { it.toModel() }
    }

    override suspend fun getCardDetail(id: String): Card {
        return api.getCardDetail(id).data.toModel()
    }
}

private fun CardDto.toModel(): Card {
    return Card(
        id = id,
        name = name,
        hp = hp,
        rarity = rarity,
        imageSmall = images?.small,
        imageLarge = images?.large,
        types = types.orEmpty(),
        setName = set?.name,
        attacks = attacks.orEmpty().map {
            Attack(
                name = it.name,
                text = it.text,
                damage = it.damage
            )
        }
    )
}