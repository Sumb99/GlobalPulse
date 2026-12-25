package com.globalpulse.app

data class Story(
    val id: Int,
    val title: String,
    val summary: String,
    val category: String,
    val region: String,
    val source: String,
    val time: String,
    val trend: Int,
    val accent: Int,
    val symbol: String,
    val body: String
)
