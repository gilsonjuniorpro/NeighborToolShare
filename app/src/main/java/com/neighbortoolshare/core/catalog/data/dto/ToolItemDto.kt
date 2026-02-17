package com.neighbortoolshare.core.catalog.data.dto

data class ToolItemDto(
    val id: String,
    val title: String,
    val category: String,
    val neighborhoodLabel: String,
    val dailyPriceMinor: Long,
    val depositMinor: Long,
    val currencyCode: String,
    val status: String,
)
