package com.neighbortoolshare.feature.demoops

import androidx.lifecycle.ViewModel
import com.neighbortoolshare.core.demo.DemoApiConfig
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DemoOpsViewModel @Inject constructor(
    val demoApiConfig: DemoApiConfig,
    val demoNetworkSimulator: DemoNetworkSimulator,
) : ViewModel()
