package com.example.myapplicationcursor

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform