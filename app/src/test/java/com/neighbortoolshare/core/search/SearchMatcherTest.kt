package com.neighbortoolshare.core.search

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.catalog.domain.ItemCategory
import com.neighbortoolshare.core.catalog.domain.ToolItemSummary
import com.neighbortoolshare.core.search.domain.SearchFilters
import com.neighbortoolshare.core.search.domain.SearchMatcher
import org.junit.Test

class SearchMatcherTest {
    private val drill = ToolItemSummary(
        id = "1",
        title = "Cordless hammer drill",
        category = "drill",
        neighborhoodLabel = "Greenwood Ave",
        dailyPriceMinor = 2500,
        depositMinor = 8000,
        currencyCode = "USD",
        status = "published",
    )

    @Test
    fun query_matchesTitle() {
        assertThat(
            SearchMatcher.matches(drill, SearchFilters(query = "hammer")),
        ).isTrue()
    }

    @Test
    fun categoryFilter_excludesMismatch() {
        assertThat(
            SearchMatcher.matches(drill, SearchFilters(category = ItemCategory.LADDER)),
        ).isFalse()
    }
}
