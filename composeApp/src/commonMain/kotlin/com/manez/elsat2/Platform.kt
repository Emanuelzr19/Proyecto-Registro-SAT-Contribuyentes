package com.manez.elsat2

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform