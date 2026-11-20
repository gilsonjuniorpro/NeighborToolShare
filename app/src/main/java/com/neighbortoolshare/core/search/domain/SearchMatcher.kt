package com.neighbortoolshare.core.search.domain

import com.neighbortoolshare.core.catalog.domain.ItemCategory
import com.neighbortoolshare.core.catalog.domain.ItemCondition
import com.neighbortoolshare.core.catalog.domain.ToolItemSummary

object SearchMatcher {
    fun matches(item: ToolItemSummary, filters: SearchFilters): Boolean {
        if (filters.query.isNotBlank() &&
            !item.title.contains(filters.query, ignoreCase = true) &&
            !item.category.contains(filters.query, ignoreCase = true)
        ) {
            return false
        }
        filters.category?.let {
            if (ItemCategory.fromStorage(item.category) != it) return false
        }
        filters.maxDailyPriceMinor?.let {
            if (item.dailyPriceMinor > it) return false
        }
        filters.maxDepositMinor?.let {
            if (item.depositMinor > it) return false
        }
        if (filters.availableTodayOnly && item.status != "published") {
            return false
        }
        filters.minCondition?.let { _ ->
            // Condition is not on summary yet; keep hook for later enrichment.
        }
        return true
    }
}
