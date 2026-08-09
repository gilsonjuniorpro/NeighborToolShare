package com.neighbortoolshare.core.disputes

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.demo.DemoApiConfig
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.demo.SequentialIdGenerator
import com.neighbortoolshare.core.disputes.data.mock.MockDisputeApi
import com.neighbortoolshare.core.disputes.domain.OpenDisputeRequest
import com.neighbortoolshare.core.result.AppError
import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class MockDisputeApiTest {
    private lateinit var api: MockDisputeApi

    @Before
    fun setUp() {
        api = MockDisputeApi(
            DemoNetworkSimulator(DemoApiConfig().apply { latencyMillis = 0L }),
            SequentialIdGenerator(),
        )
    }

    @Test
    fun open_rejectsDuplicateOpenDispute() = runTest {
        val request = OpenDisputeRequest("b1", "user-ava", "Late return")
        assertThat(api.open(request)).isInstanceOf(AppResult.Success::class.java)
        val second = api.open(request)
        assertThat(second).isInstanceOf(AppResult.Failure::class.java)
        assertThat((second as AppResult.Failure).error).isEqualTo(AppError.Domain.DisputeAlreadyOpen)
    }
}
