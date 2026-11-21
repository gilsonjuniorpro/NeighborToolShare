package com.neighbortoolshare.core.demo

import org.junit.Assert.assertEquals
import org.junit.Test

class DemoNetworkSimulatorLatencyTest {
    @Test
    fun cycleLatency_walksPresets() {
        val config = DemoApiConfig()
        config.latencyMillis = 0
        val simulator = DemoNetworkSimulator(config)
        assertEquals(250L, simulator.cycleLatency())
        assertEquals(1000L, simulator.cycleLatency())
    }
}
