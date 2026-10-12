package com.neighbortoolshare.core.demo.data.seed

import com.neighbortoolshare.core.catalog.data.dto.ToolItemDto
import com.neighbortoolshare.core.money.Money

object CatalogSeed {
    fun tools(): List<ToolItemDto> = listOf(
        ToolItemDto(
            id = "tool-drill-01",
            title = "Cordless hammer drill",
            category = "drill",
            neighborhoodLabel = "Greenwood Ave",
            dailyPriceMinor = 2_500,
            depositMinor = 8_000,
            currencyCode = Money.DEFAULT_CURRENCY_CODE,
            status = "published",
        ),
        ToolItemDto(
            id = "tool-ladder-01",
            title = "12ft extension ladder",
            category = "ladder",
            neighborhoodLabel = "Maple Court",
            dailyPriceMinor = 1_800,
            depositMinor = 6_000,
            currencyCode = Money.DEFAULT_CURRENCY_CODE,
            status = "published",
        ),
        ToolItemDto(
            id = "tool-sew-01",
            title = "Portable sewing machine",
            category = "sewing_machine",
            neighborhoodLabel = "Oak Street",
            dailyPriceMinor = 1_200,
            depositMinor = 4_500,
            currencyCode = Money.DEFAULT_CURRENCY_CODE,
            status = "published",
        ),
        ToolItemDto(
            id = "tool-vac-01",
            title = "Shop vacuum",
            category = "vacuum",
            neighborhoodLabel = "Greenwood Ave",
            dailyPriceMinor = 1_500,
            depositMinor = 3_500,
            currencyCode = Money.DEFAULT_CURRENCY_CODE,
            status = "paused",
        ),
        ToolItemDto(
            id = "tool-gen-01",
            title = "2000W portable generator",
            category = "generator",
            neighborhoodLabel = "River Bend",
            dailyPriceMinor = 4_500,
            depositMinor = 25_000,
            currencyCode = Money.DEFAULT_CURRENCY_CODE,
            status = "published",
        ),
        ToolItemDto(
            id = "tool-camp-01",
            title = "4-person camping tent",
            category = "camping",
            neighborhoodLabel = "Hillside Trail",
            dailyPriceMinor = 2_200,
            depositMinor = 7_500,
            currencyCode = Money.DEFAULT_CURRENCY_CODE,
            status = "published",
        ),
        ToolItemDto(
            id = "tool-saw-01",
            title = "Circular saw",
            category = "saw",
            neighborhoodLabel = "Maple Court",
            dailyPriceMinor = 2_800,
            depositMinor = 9_000,
            currencyCode = Money.DEFAULT_CURRENCY_CODE,
            status = "published",
        ),
        ToolItemDto(
            id = "tool-wash-01",
            title = "Electric pressure washer",
            category = "other",
            neighborhoodLabel = "River Bend",
            dailyPriceMinor = 3200,
            depositMinor = 12000,
            currencyCode = Money.DEFAULT_CURRENCY_CODE,
            status = "published",
        ),
    )
}
