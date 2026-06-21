package org.example.project.android

import org.example.project.di.AppContainer
import org.example.project.remote.RetrofitProvider
import org.example.project.remote.repository.AndroidCardRepository
import org.example.project.repository.CardRepository

class AndroidAppContainer : AppContainer {
    override val cardRepository: CardRepository by lazy {
        AndroidCardRepository(RetrofitProvider.api)
    }
}