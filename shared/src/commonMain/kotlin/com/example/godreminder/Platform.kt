package com.example.godreminder

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
