package com.neighbortoolshare.core.auth

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.auth.data.mock.MockAuthApi
import com.neighbortoolshare.core.demo.DemoApiConfig
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.demo.SequentialIdGenerator
import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class MockAuthApiTest {
    private lateinit var api: MockAuthApi

    @Before
    fun setUp() {
        val config = DemoApiConfig().apply { latencyMillis = 0L }
        api = MockAuthApi(
            simulator = DemoNetworkSimulator(config),
            idGenerator = SequentialIdGenerator(),
        )
    }

    @Test
    fun requestOtp_returnsDemoHint() = runTest {
        val result = api.requestOtp("ava@neighbor.demo")
        assertThat(result).isInstanceOf(AppResult.Success::class.java)
        val challenge = (result as AppResult.Success).value
        assertThat(challenge.demoCodeHint).isEqualTo(MockAuthApi.DEMO_OTP_CODE)
        assertThat(challenge.maskedDestination).contains("@neighbor.demo")
    }

    @Test
    fun verifyOtp_withCorrectCode_returnsSeededUser() = runTest {
        val challenge = (api.requestOtp("marcus@neighbor.demo") as AppResult.Success).value
        val userResult = api.verifyOtp(challenge.challengeId, MockAuthApi.DEMO_OTP_CODE)
        val user = (userResult as AppResult.Success).value
        assertThat(user.displayName).isEqualTo("Marcus Ortiz")
        assertThat(user.verificationLevel).isEqualTo("TRUSTED_NEIGHBOR")
    }

    @Test
    fun verifyOtp_withWrongCode_fails() = runTest {
        val challenge = (api.requestOtp("ava@neighbor.demo") as AppResult.Success).value
        val userResult = api.verifyOtp(challenge.challengeId, "000000")
        assertThat(userResult).isInstanceOf(AppResult.Failure::class.java)
    }
}
