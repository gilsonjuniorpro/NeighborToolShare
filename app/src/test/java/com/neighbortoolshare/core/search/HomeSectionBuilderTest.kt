package com.neighbortoolshare.core.search

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.catalog.domain.ToolItemSummary
import com.neighbortoolshare.core.search.domain.HomeSectionBuilder
import com.neighbortoolshare.core.search.domain.HomeSectionType
import org.junit.Test

class HomeSectionBuilderTest {
    @Test
    fun buildsFourSections() {
        val items = listOf(
            ToolItemSummary("1", "A", "drill", "N", 100, 500, "USD", "published"),
            ToolItemSummary("2", "B", "ladder", "N", 200, 100, "USD", "published"),
        )
        val sections = HomeSectionBuilder.build(items)
        assertThat(sections).hasSize(4)
        assertThat(sections.map { it.type }).contains(HomeSectionType.LOW_DEPOSIT)
        assertThat(sections.first { it.type == HomeSectionType.LOW_DEPOSIT }.items.first().id)
            .isEqualTo("2")
    }
}
