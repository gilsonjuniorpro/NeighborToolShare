package com.neighbortoolshare.core.wallet

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.demo.DemoApiConfig
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.core.result.AppResult
import com.neighbortoolshare.core.wallet.data.mock.MockWalletApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class MockWalletApiTest {
    private lateinit var api: MockWalletApi

    @Before
    fun setUp() {
        api = MockWalletApi(DemoNetworkSimulator(DemoApiConfig().apply { latencyMillis = 0L }))
    }

    @Test
    fun requestPayout_movesAvailableToPending() = runTest {
        val before = (api.getBalance("user-marcus") as AppResult.Success).value
        val after = (api.requestPayout("user-marcus", before.available) as AppResult.Success).value
        assertThat(after.available.isZero()).isTrue()
        assertThat(after.pendingPayout).isEqualTo(before.available)
    }

    @Test
    fun requestPayout_rejectsOverdraft() = runTest {
        val result = api.requestPayout("user-marcus", Money.usd(999_999))
        assertThat(result).isInstanceOf(AppResult.Failure::class.java)
    }
}
