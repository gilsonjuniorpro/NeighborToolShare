package com.neighbortoolshare.core.demo

import javax.inject.Inject
import javax.inject.Singleton

/**
 * Runtime knobs for the in-app mock backend (latency, failures, timeouts).
 */
@Singleton
class DemoApiConfig @Inject constructor() {
    @Volatile
    var latencyMillis: Long = DEFAULT_LATENCY_MILLIS

    @Volatile
    var forceFailure: Boolean = false

    @Volatile
    var forceTimeout: Boolean = false

    fun reset() {
        latencyMillis = DEFAULT_LATENCY_MILLIS
        forceFailure = false
        forceTimeout = false
    }

    companion object {
        const val DEFAULT_LATENCY_MILLIS = 250L
        val LATENCY_PRESETS: List<Long> = listOf(0L, 250L, 1_000L, 2_000L)
    }
}
