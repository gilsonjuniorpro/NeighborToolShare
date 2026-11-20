package com.neighbortoolshare.core.catalog.domain

data class ItemPolicies(
    val itemId: String,
    val minDurationHours: Int = 1,
    val maxDurationHours: Int = 72,
    val verifiedOnly: Boolean = false,
    val checklistRequired: Boolean = true,
) {
    init {
        require(minDurationHours > 0)
        require(maxDurationHours >= minDurationHours)
    }
}
