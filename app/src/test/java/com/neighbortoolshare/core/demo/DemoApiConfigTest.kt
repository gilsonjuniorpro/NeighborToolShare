package com.neighbortoolshare.core.demo

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class DemoApiConfigTest {
    @Test
    fun reset_restoresDefaults() {
        val config = DemoApiConfig()
        config.latencyMillis = 2000
        config.forceFailure = true
        config.forceTimeout = true
        config.reset()
        assertEquals(DemoApiConfig.DEFAULT_LATENCY_MILLIS, config.latencyMillis)
        assertFalse(config.forceFailure)
        assertFalse(config.forceTimeout)
    }
}
