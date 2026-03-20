package dev.sayed.delivery_system

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform