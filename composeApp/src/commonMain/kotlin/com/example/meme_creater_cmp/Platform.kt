package com.example.meme_creater_cmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform