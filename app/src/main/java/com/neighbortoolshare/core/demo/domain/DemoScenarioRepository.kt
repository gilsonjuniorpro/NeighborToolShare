package com.neighbortoolshare.core.demo.domain

import com.neighbortoolshare.core.result.AppResult

interface DemoScenarioRepository {
    suspend fun restoreDemoData(): AppResult<Unit>
}
