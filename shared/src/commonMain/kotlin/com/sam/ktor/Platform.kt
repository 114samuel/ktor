package com.sam.ktor

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform