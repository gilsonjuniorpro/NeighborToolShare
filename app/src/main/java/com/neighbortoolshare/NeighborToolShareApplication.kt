package com.neighbortoolshare

import android.app.Application
import com.neighbortoolshare.core.demo.DemoSeedInitializer
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class NeighborToolShareApplication : Application() {
    @Inject
    lateinit var demoSeedInitializer: DemoSeedInitializer

    override fun onCreate() {
        super.onCreate()
        demoSeedInitializer.ensureSeeded()
    }
}
