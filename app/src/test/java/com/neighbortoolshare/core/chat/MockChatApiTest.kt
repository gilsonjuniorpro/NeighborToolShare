package com.neighbortoolshare.core.chat

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.chat.data.mock.MockChatApi
import com.neighbortoolshare.core.demo.DemoApiConfig
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.demo.SequentialIdGenerator
import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class MockChatApiTest {
    private lateinit var api: MockChatApi

    @Before
    fun setUp() {
        api = MockChatApi(
            DemoNetworkSimulator(DemoApiConfig().apply { latencyMillis = 0L }),
            SequentialIdGenerator(),
        )
    }

    @Test
    fun sendMessage_appearsInList() = runTest {
        api.sendMessage("booking-1", "user-ava", "See you at 5")
        val messages = (api.listMessages("booking-1") as AppResult.Success).value
        assertThat(messages).hasSize(1)
        assertThat(messages.first().body).isEqualTo("See you at 5")
    }
}
