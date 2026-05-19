package com.neighbortoolshare.core.search.domain

import com.neighbortoolshare.core.catalog.domain.ToolItemSummary

object HomeSectionBuilder {
    fun build(items: List<ToolItemSummary>): List<HomeSection> {
        val published = items.filter { it.status == "published" }
        return listOf(
            HomeSection(HomeSectionType.NEAR_YOU, published.take(5)),
            HomeSection(
                HomeSectionType.AVAILABLE_TODAY,
                published.filter { it.status == "published" }.take(5),
            ),
            HomeSection(
                HomeSectionType.LOW_DEPOSIT,
                published.sortedBy { it.depositMinor }.take(5),
            ),
            HomeSection(
                HomeSectionType.POPULAR_IN_NEIGHBORHOOD,
                published.takeLast(5),
            ),
        )
    }
}
