package com.neighbortoolshare.feature.demoops

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.neighbortoolshare.R
import com.neighbortoolshare.core.demo.DemoApiConfig
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.demo.domain.DemoScenario
import com.neighbortoolshare.core.demo.domain.DemoScenarioApplier
import com.neighbortoolshare.core.ui.PrimaryButton


@Composable
fun DemoOpsRoute(
    onBack: () -> Unit,
    viewModel: DemoOpsViewModel = hiltViewModel(),
) {
    DemoOpsScreen(
        onBack = onBack,
        demoApiConfig = viewModel.demoApiConfig,
        demoNetworkSimulator = viewModel.demoNetworkSimulator,
    )
}

@Composable
fun DemoOpsScreen(
    onBack: () -> Unit,
    demoApiConfig: DemoApiConfig? = null,
    demoNetworkSimulator: DemoNetworkSimulator? = null,
    modifier: Modifier = Modifier,
) {
    var selected by rememberSaveable { mutableStateOf(DemoScenario.HAPPY_PATH.name) }
    val scenario = DemoScenario.valueOf(selected)
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = stringResource(R.string.demo_ops_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(text = stringResource(R.string.demo_ops_hint))
        DemoScenario.entries.forEach { option ->
            PrimaryButton(
                text = option.name,
                onClick = { selected = option.name },
            )
        }
        Text(
            text = DemoScenarioApplier.operatorHint(scenario),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        if (demoApiConfig != null && demoNetworkSimulator != null) {
            var latencyLabel by rememberSaveable { mutableStateOf(demoApiConfig.latencyMillis.toString()) }
            Text(text = stringResource(R.string.demo_ops_latency, latencyLabel))
            PrimaryButton(
                text = stringResource(R.string.demo_ops_cycle_latency),
                onClick = { latencyLabel = demoNetworkSimulator.cycleLatency().toString() },
            )
            var failureOn by rememberSaveable { mutableStateOf(demoApiConfig.forceFailure) }
            PrimaryButton(
                text = stringResource(
                    if (failureOn) R.string.demo_ops_failure_on else R.string.demo_ops_failure_off,
                ),
                onClick = {
                    demoApiConfig.forceFailure = !demoApiConfig.forceFailure
                    failureOn = demoApiConfig.forceFailure
                },
            )
            var timeoutOn by rememberSaveable { mutableStateOf(demoApiConfig.forceTimeout) }
            PrimaryButton(
                text = stringResource(
                    if (timeoutOn) R.string.demo_ops_timeout_on else R.string.demo_ops_timeout_off,
                ),
                onClick = {
                    demoApiConfig.forceTimeout = !demoApiConfig.forceTimeout
                    timeoutOn = demoApiConfig.forceTimeout
                },
            )
            PrimaryButton(
                text = stringResource(R.string.demo_ops_reset_knobs),
                onClick = {
                    demoApiConfig.reset()
                    latencyLabel = demoApiConfig.latencyMillis.toString()
                    failureOn = false
                    timeoutOn = false
                },
            )
        }
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
