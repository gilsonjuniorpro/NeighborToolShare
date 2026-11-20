package com.neighbortoolshare.core.catalog

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.catalog.domain.ItemStatus
import org.junit.Test

class ItemStatusTest {
    @Test
    fun fromStorage_parsesPublished() {
        assertThat(ItemStatus.fromStorage("published")).isEqualTo(ItemStatus.PUBLISHED)
    }

    @Test
    fun fromStorage_unknownDefaultsToDraft() {
        assertThat(ItemStatus.fromStorage("nope")).isEqualTo(ItemStatus.DRAFT)
    }
}
