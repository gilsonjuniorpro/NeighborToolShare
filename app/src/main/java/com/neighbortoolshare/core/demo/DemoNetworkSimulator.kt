package com.neighbortoolshare.core.demo

import com.neighbortoolshare.core.result.AppError
import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Applies configurable latency and failure modes around mock API calls.
 */
@Singleton
class DemoNetworkSimulator @Inject constructor(
    private val config: DemoApiConfig,
) {
    suspend fun <T> run(block: suspend () -> T): AppResult<T> {
        val latency = config.latencyMillis
        if (latency > 0) {
            delay(latency)
        }
        if (config.forceTimeout) {
            return AppResult.failure(AppError.Network(message = TIMEOUT_MESSAGE, timedOut = true))
        }
        if (config.forceFailure) {
            return AppResult.failure(AppError.Network(message = FORCED_FAILURE_MESSAGE))
        }
        return try {
            AppResult.success(block())
        } catch (error: Exception) {
            AppResult.failure(
                AppError.Unknown(
                    message = error.message ?: "Unexpected mock failure",
                    causeMessage = error::class.java.simpleName,
                ),
            )
        }
    }

    fun cycleLatency(): Long {
        val presets = DemoApiConfig.LATENCY_PRESETS
        val index = presets.indexOf(config.latencyMillis)
        config.latencyMillis = if (index < 0 || index >= presets.lastIndex) {
            presets.first()
        } else {
            presets[index + 1]
        }
        return config.latencyMillis
    }

    companion object {
        const val FORCED_FAILURE_MESSAGE = "Demo network failure"
        const val TIMEOUT_MESSAGE = "Demo network timeout"
    }
}
