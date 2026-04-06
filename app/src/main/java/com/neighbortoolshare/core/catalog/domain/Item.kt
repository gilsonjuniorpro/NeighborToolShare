package com.neighbortoolshare.core.catalog.domain

import com.neighbortoolshare.core.money.Money

data class Item(
    val id: String,
    val ownerUserId: String,
    val title: String,
    val description: String,
    val category: ItemCategory,
    val condition: ItemCondition,
    val status: ItemStatus,
    val replacementValue: Money,
    val rules: String,
    val includedAccessories: List<String>,
    val neighborhoodLabel: String,
    val verifiedOnly: Boolean,
    val checklistRequired: Boolean,
)
