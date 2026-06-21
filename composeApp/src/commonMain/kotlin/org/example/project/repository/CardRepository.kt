package org.example.project.repository

//import org.example.project.model.Card

//interface CardRepository {
//    suspend fun getCards(page: Int = 1, pageSize: Int = 20): List<Card>
//    suspend fun searchCards(keyword: String, page: Int = 1, pageSize: Int = 20): List<Card>
//    suspend fun getCardDetail(id: String): Card
//}

import org.example.project.model.Card

interface CardRepository {
    suspend fun getCards(page: Int = 1, pageSize: Int = 10): List<Card>
    suspend fun searchCards(keyword: String, page: Int = 1, pageSize: Int = 10): List<Card>
    suspend fun getCardDetail(id: String): Card
}