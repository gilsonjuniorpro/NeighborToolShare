package com.neighbortoolshare.core.demo

import com.neighbortoolshare.core.demo.domain.DemoScenarioRepository
import com.neighbortoolshare.core.logging.AppLog
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Loads seed catalog once when the process starts so the empty mock store is never blank.
 */
@Singleton
class DemoSeedInitializer @Inject constructor(
    private val demoScenarioRepository: DemoScenarioRepository,
    private val appLog: AppLog,
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    @Volatile
    private var started = false

    fun ensureSeeded() {
        if (started) return
        started = true
        scope.launch {
            val result = demoScenarioRepository.restoreDemoData()
            if (result.isFailure) {
                appLog.e(TAG, "Failed to seed demo data", null)
            }
        }
    }

    companion object {
        private const val TAG = "DemoSeedInitializer"
    }
}
