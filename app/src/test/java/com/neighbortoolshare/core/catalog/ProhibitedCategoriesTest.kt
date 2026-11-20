package com.neighbortoolshare.core.catalog

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.catalog.domain.ItemCategory
import com.neighbortoolshare.core.catalog.domain.ProhibitedCategories
import org.junit.Test

class ProhibitedCategoriesTest {
    @Test
    fun weapon_isProhibited() {
        assertThat(ProhibitedCategories.isProhibited("weapon")).isTrue()
    }

    @Test
    fun drill_isAllowed() {
        assertThat(ProhibitedCategories.isProhibited(ItemCategory.DRILL)).isFalse()
    }
}
