package org.example.project.remote

//import org.example.project.remote.dto.CardListResponseDto
//import org.example.project.remote.dto.SingleCardResponseDto
//import retrofit2.http.GET
//import retrofit2.http.Path
//import retrofit2.http.Query
//
//interface PokemonTcgApi {
//
//    @GET("v2/cards")
//    suspend fun getCards(
//        @Query("page") page: Int = 1,
//        @Query("pageSize") pageSize: Int = 10,
//        @Query("select") select: String =
//            "id,name,hp,rarity,images.small,images.large,types,set.name,attacks"
//    ): CardListResponseDto
//
//    @GET("v2/cards")
//    suspend fun searchCards(
//        @Query("q") query: String,
//        @Query("page") page: Int = 1,
//        @Query("pageSize") pageSize: Int = 10,
//        @Query("select") select: String =
//            "id,name,hp,rarity,images.small,images.large,types,set.name,attacks"
//    ): CardListResponseDto
//
//    @GET("v2/cards/{id}")
//    suspend fun getCardDetail(
//        @Path("id") id: String
//    ): SingleCardResponseDto
//}

import org.example.project.remote.dto.CardListResponseDto
import org.example.project.remote.dto.SingleCardResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokemonTcgApi {

    @GET("v2/cards")
    suspend fun getCards(
        @Query("page") page: Int = 1,
        @Query("pageSize") pageSize: Int = 10
    ): CardListResponseDto

    @GET("v2/cards")
    suspend fun searchCards(
        @Query("q") query: String,
        @Query("page") page: Int = 1,
        @Query("pageSize") pageSize: Int = 10
    ): CardListResponseDto

    @GET("v2/cards/{id}")
    suspend fun getCardDetail(
        @Path("id") id: String
    ): SingleCardResponseDto

    // テストのために追加（jsonのみを返す　テストの時はコメントアウトを外す）
//    @GET("v2/sets")
//    suspend fun getSets(
//        @Query("page") page: Int = 1,
//        @Query("pageSize") pageSize: Int = 10
//    ): okhttp3.ResponseBody

}