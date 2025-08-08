package org.example.movies_data_app

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "MoviesDataApp",
    ) {
        App()
    }
}