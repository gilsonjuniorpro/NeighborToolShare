package com.neighbortoolshare.core.demo

import com.neighbortoolshare.core.demo.data.seed.CatalogSeed
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogSeedCountTest {
    @Test
    fun tools_hasExpandedCatalog() {
        assertTrue(CatalogSeed.tools().size >= 20)
    }
}
