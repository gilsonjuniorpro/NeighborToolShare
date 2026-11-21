package com.neighbortoolshare.core.neighborhood

import com.neighbortoolshare.core.demo.DemoApiConfig
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.neighborhood.data.mock.MockNeighborhoodApi
import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MockNeighborhoodApiTest {
    @Test
    fun listGroups_returnsSeededCircles() = runBlocking {
        val api = MockNeighborhoodApi(DemoNetworkSimulator(DemoApiConfig().apply { latencyMillis = 0 }))
        val result = api.listGroups()
        assertTrue(result is AppResult.Success)
        val groups = (result as AppResult.Success).value
        assertEquals(2, groups.size)
        assertEquals("Riverside Tool Circle", groups.first().name)
    }
}
