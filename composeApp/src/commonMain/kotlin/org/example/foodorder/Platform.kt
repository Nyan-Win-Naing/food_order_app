package org.example.foodorder

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform