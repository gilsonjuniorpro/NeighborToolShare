package com.neighbortoolshare.core.catalog.domain

object ProhibitedCategories {
    private val blockedKeys = setOf(
        "weapon",
        "firearm",
        "explosive",
        "hazardous_chemical",
    )

    fun isProhibited(categoryKey: String): Boolean =
        blockedKeys.contains(categoryKey.lowercase().trim())

    fun isProhibited(category: ItemCategory): Boolean =
        isProhibited(category.storageKey)
}
