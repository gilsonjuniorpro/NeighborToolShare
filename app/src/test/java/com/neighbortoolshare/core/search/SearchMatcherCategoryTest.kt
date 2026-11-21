package com.neighbortoolshare.core.search

import com.neighbortoolshare.core.catalog.domain.ItemCategory
import com.neighbortoolshare.core.catalog.domain.ToolItemSummary
import com.neighbortoolshare.core.search.domain.SearchFilters
import com.neighbortoolshare.core.search.domain.SearchMatcher
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SearchMatcherCategoryTest {
    private val drill = ToolItemSummary(
        id = "1",
        title = "Drill",
        category = "drill",
        neighborhoodLabel = "A",
        dailyPriceMinor = 1000,
        depositMinor = 2000,
        currencyCode = "USD",
        status = "published",
    )

    @Test
    fun matches_when_category_equals() {
        assertTrue(
            SearchMatcher.matches(drill, SearchFilters(category = ItemCategory.DRILL)),
        )
    }

    @Test
    fun rejects_when_category_differs() {
        assertFalse(
            SearchMatcher.matches(drill, SearchFilters(category = ItemCategory.SAW)),
        )
    }
}
