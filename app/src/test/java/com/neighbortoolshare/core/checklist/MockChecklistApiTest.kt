package com.neighbortoolshare.core.checklist

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.checklist.data.mock.MockChecklistApi
import com.neighbortoolshare.core.checklist.domain.ChecklistPhoto
import com.neighbortoolshare.core.checklist.domain.ChecklistPhotoSlot
import com.neighbortoolshare.core.checklist.domain.PickupChecklist
import com.neighbortoolshare.core.demo.DemoApiConfig
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class MockChecklistApiTest {
    private lateinit var api: MockChecklistApi

    @Before
    fun setUp() {
        val config = DemoApiConfig().apply { latencyMillis = 0L }
        api = MockChecklistApi(DemoNetworkSimulator(config))
    }

    @Test
    fun savePickup_roundTrips() = runTest {
        val checklist = PickupChecklist(
            bookingId = "b1",
            photos = listOf(ChecklistPhoto(ChecklistPhotoSlot.FRONT, "front")),
            borrowerConfirmed = true,
        )
        val saved = (api.savePickup(checklist) as AppResult.Success).value
        val loaded = (api.getPickup("b1") as AppResult.Success).value
        assertThat(loaded).isEqualTo(saved)
        assertThat(loaded.borrowerConfirmed).isTrue()
    }
}
