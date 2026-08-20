package com.neighbortoolshare.core.demo

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.demo.domain.DemoScenario
import com.neighbortoolshare.core.demo.domain.DemoScenarioApplier
import org.junit.Test

class DemoScenarioApplierTest {
    @Test
    fun everyScenario_hasNonBlankHint() {
        DemoScenario.entries.forEach { scenario ->
            assertThat(DemoScenarioApplier.operatorHint(scenario)).isNotEmpty()
        }
    }
}
