package com.neighbortoolshare.core.search.domain

import com.neighbortoolshare.core.catalog.domain.ToolItemSummary

enum class HomeSectionType {
    NEAR_YOU,
    AVAILABLE_TODAY,
    LOW_DEPOSIT,
    POPULAR_IN_NEIGHBORHOOD,
}

data class HomeSection(
    val type: HomeSectionType,
    val items: List<ToolItemSummary>,
)
