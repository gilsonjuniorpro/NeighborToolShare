package com.neighbortoolshare.core.escrow

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.demo.DemoApiConfig
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.demo.SequentialIdGenerator
import com.neighbortoolshare.core.escrow.data.mock.MockDepositApi
import com.neighbortoolshare.core.escrow.domain.AuthorizeDepositRequest
import com.neighbortoolshare.core.escrow.domain.DepositStatus
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class MockDepositApiTest {
    private lateinit var api: MockDepositApi

    @Before
    fun setUp() {
        val config = DemoApiConfig().apply { latencyMillis = 0L }
        api = MockDepositApi(
            simulator = DemoNetworkSimulator(config),
            idGenerator = SequentialIdGenerator(),
        )
    }

    @Test
    fun authorize_thenCapture_thenRelease() = runTest {
        val authorized = (api.authorize(
            AuthorizeDepositRequest(
                bookingId = "booking-1",
                amount = Money.usd(8000),
                idempotencyKey = "dep-1",
            ),
        ) as AppResult.Success).value
        assertThat(authorized.status).isEqualTo(DepositStatus.AUTHORIZED)

        val held = (api.capture("booking-1", Money.usd(8000)) as AppResult.Success).value
        assertThat(held.status).isEqualTo(DepositStatus.HELD)

        val released = (api.release("booking-1") as AppResult.Success).value
        assertThat(released.status).isEqualTo(DepositStatus.RELEASED)
    }

    @Test
    fun authorize_isIdempotent() = runTest {
        val request = AuthorizeDepositRequest(
            bookingId = "booking-2",
            amount = Money.usd(5000),
            idempotencyKey = "same-dep",
        )
        val first = (api.authorize(request) as AppResult.Success).value
        val second = (api.authorize(request) as AppResult.Success).value
        assertThat(second.id).isEqualTo(first.id)
    }
}
