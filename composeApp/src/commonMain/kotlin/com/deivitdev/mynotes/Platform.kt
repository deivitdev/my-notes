package com.deivitdev.mynotes

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform