package com.neighbortoolshare.core.di

import com.neighbortoolshare.core.catalog.data.CatalogDataSource
import com.neighbortoolshare.core.catalog.data.CatalogRepositoryImpl
import com.neighbortoolshare.core.catalog.data.mock.MockCatalogApi
import com.neighbortoolshare.core.catalog.domain.CatalogRepository
import com.neighbortoolshare.core.demo.IdGenerator
import com.neighbortoolshare.core.demo.SequentialIdGenerator
import com.neighbortoolshare.core.demo.data.DemoScenarioRepositoryImpl
import com.neighbortoolshare.core.demo.domain.DemoScenarioRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class MockBackendModule {
    @Binds
    @Singleton
    abstract fun bindIdGenerator(impl: SequentialIdGenerator): IdGenerator

    @Binds
    @Singleton
    abstract fun bindCatalogDataSource(impl: MockCatalogApi): CatalogDataSource

    @Binds
    @Singleton
    abstract fun bindCatalogRepository(impl: CatalogRepositoryImpl): CatalogRepository

    @Binds
    @Singleton
    abstract fun bindDemoScenarioRepository(impl: DemoScenarioRepositoryImpl): DemoScenarioRepository
}
