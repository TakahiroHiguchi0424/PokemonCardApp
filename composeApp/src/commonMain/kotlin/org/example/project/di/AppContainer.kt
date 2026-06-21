package org.example.project.di

import org.example.project.repository.CardRepository

interface AppContainer {
    val cardRepository: CardRepository
}