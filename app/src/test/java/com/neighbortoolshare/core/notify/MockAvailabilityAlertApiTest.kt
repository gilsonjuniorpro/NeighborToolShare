package com.neighbortoolshare.core.notify

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.demo.DemoApiConfig
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.demo.SequentialIdGenerator
import com.neighbortoolshare.core.notify.data.mock.MockAvailabilityAlertApi
import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class MockAvailabilityAlertApiTest {
    private lateinit var api: MockAvailabilityAlertApi

    @Before
    fun setUp() {
        val config = DemoApiConfig().apply { latencyMillis = 0L }
        api = MockAvailabilityAlertApi(
            simulator = DemoNetworkSimulator(config),
            idGenerator = SequentialIdGenerator(),
        )
    }

    @Test
    fun subscribe_isIdempotentPerUserAndItem() = runTest {
        val first = (api.subscribe("tool-1", "user-ava") as AppResult.Success).value
        val second = (api.subscribe("tool-1", "user-ava") as AppResult.Success).value
        assertThat(second.id).isEqualTo(first.id)
        assertThat(api.observeAlerts("user-ava").first()).hasSize(1)
    }
}
