package org.example.project.remote

//import okhttp3.Interceptor
//import okhttp3.OkHttpClient
//import okhttp3.Protocol
//import okhttp3.logging.HttpLoggingInterceptor
//import org.example.project.BuildConfig
//import retrofit2.Retrofit
//import retrofit2.converter.gson.GsonConverterFactory
//import java.util.concurrent.TimeUnit
//
//object RetrofitProvider {
//
//    private const val BASE_URL = "https://api.pokemontcg.io/"
//
//    private val authInterceptor = Interceptor { chain ->
//        val requestBuilder = chain.request().newBuilder()
//
//        if (BuildConfig.POKEMON_TCG_API_KEY.isNotBlank()) {
//            requestBuilder.addHeader("X-Api-Key", BuildConfig.POKEMON_TCG_API_KEY)
//        }
//
//        chain.proceed(requestBuilder.build())
//    }
//
//    private val loggingInterceptor = HttpLoggingInterceptor().apply {
//        level = HttpLoggingInterceptor.Level.BODY
//    }
//
//    private val okHttpClient = OkHttpClient.Builder()
//        .addInterceptor(authInterceptor)
//        .addInterceptor(loggingInterceptor)
//        .protocols(listOf(Protocol.HTTP_1_1))
//        .connectTimeout(15, TimeUnit.SECONDS)
//        .readTimeout(15, TimeUnit.SECONDS)
//        .writeTimeout(15, TimeUnit.SECONDS)
//        .retryOnConnectionFailure(true)
//        .build()
//
//    val api: PokemonTcgApi by lazy {
//        Retrofit.Builder()
//            .baseUrl(BASE_URL)
//            .client(okHttpClient)
//            .addConverterFactory(GsonConverterFactory.create())
//            .build()
//            .create(PokemonTcgApi::class.java)
//    }
//}

import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitProvider {

    private const val BASE_URL = "https://api.pokemontcg.io/"

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .protocols(listOf(Protocol.HTTP_1_1))
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .writeTimeout(15, TimeUnit.SECONDS)
        .retryOnConnectionFailure(true)
        .build()

    val api: PokemonTcgApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PokemonTcgApi::class.java)
    }
}