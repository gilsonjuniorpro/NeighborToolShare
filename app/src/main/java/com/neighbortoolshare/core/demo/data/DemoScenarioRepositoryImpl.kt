package com.neighbortoolshare.core.demo.data

import com.neighbortoolshare.core.catalog.data.mock.MockCatalogApi
import com.neighbortoolshare.core.demo.DemoApiConfig
import com.neighbortoolshare.core.demo.IdGenerator
import com.neighbortoolshare.core.demo.data.seed.CatalogSeed
import com.neighbortoolshare.core.demo.domain.DemoScenarioRepository
import com.neighbortoolshare.core.logging.AppLog
import com.neighbortoolshare.core.result.AppResult
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DemoScenarioRepositoryImpl @Inject constructor(
    private val catalogApi: MockCatalogApi,
    private val idGenerator: IdGenerator,
    private val apiConfig: DemoApiConfig,
    private val appLog: AppLog,
) : DemoScenarioRepository {
    override suspend fun restoreDemoData(): AppResult<Unit> {
        idGenerator.reset()
        apiConfig.reset()
        catalogApi.replaceAll(CatalogSeed.tools())
        appLog.i(TAG, "Demo data restored (${CatalogSeed.tools().size} tools)")
        return AppResult.success(Unit)
    }

    companion object {
        private const val TAG = "DemoScenario"
    }
}
