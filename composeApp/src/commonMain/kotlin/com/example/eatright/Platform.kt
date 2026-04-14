package com.example.eatright

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform