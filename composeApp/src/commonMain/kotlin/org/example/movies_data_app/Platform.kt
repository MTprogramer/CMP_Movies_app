package org.example.movies_data_app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform