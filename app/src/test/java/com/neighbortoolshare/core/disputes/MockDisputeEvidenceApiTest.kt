package com.neighbortoolshare.core.disputes

import com.neighbortoolshare.core.disputes.data.mock.MockDisputeEvidenceApi
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class MockDisputeEvidenceApiTest {
    @Test
    fun listForDispute_returnsTwoItems() = runBlocking {
        val api = MockDisputeEvidenceApi()
        val items = api.listForDispute("d1")
        assertEquals(2, items.size)
        assertEquals("Pickup checklist photos", items.first().label)
    }
}
