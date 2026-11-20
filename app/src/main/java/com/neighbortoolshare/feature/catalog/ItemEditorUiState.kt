package com.neighbortoolshare.feature.catalog

import com.neighbortoolshare.core.catalog.domain.BillingPeriod
import com.neighbortoolshare.core.catalog.domain.ItemCategory
import com.neighbortoolshare.core.catalog.domain.ItemCondition
import com.neighbortoolshare.core.catalog.domain.ItemStatus

data class ItemEditorUiState(
    val itemId: String = "",
    val title: String = "",
    val description: String = "",
    val category: ItemCategory = ItemCategory.DRILL,
    val condition: ItemCondition = ItemCondition.GOOD,
    val status: ItemStatus = ItemStatus.DRAFT,
    val neighborhoodLabel: String = "Greenwood Ave",
    val dailyPriceMinor: String = "2500",
    val depositMinor: String = "8000",
    val replacementValueMinor: String = "20000",
    val rules: String = "",
    val accessoriesCsv: String = "",
    val verifiedOnly: Boolean = false,
    val checklistRequired: Boolean = true,
    val photoCount: Int = 0,
    val selectedBillingPeriod: BillingPeriod = BillingPeriod.DAY,
    val platformFeePreviewMinor: Long = 0,
    val suggestedDepositMinor: Long = 0,
    val isSaving: Boolean = false,
    val errorMessage: String? = null,
    val saved: Boolean = false,
)
