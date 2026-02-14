package com.reringuy.sudokukmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform