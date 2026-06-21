package org.example.project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import org.example.project.android.AndroidAppContainer

class MainActivity : ComponentActivity() {
    

    private val appContainer by lazy { AndroidAppContainer() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            App(appContainer = appContainer)
        }
    }
}