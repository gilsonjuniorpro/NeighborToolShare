#!/usr/bin/env bash
# Ships the next finishing slices. Keep branches after merge.
set -euo pipefail
cd "$(dirname "$0")/.."
ship() {
  local branch="$1" title="$2" body="$3"
  git push -u origin "$branch"
  gh pr create --base main --head "$branch" --title "$title" --body "$body" >/dev/null
  local pr; pr=$(gh pr list --head "$branch" --json number -q '.[0].number')
  gh pr merge "$pr" --merge >/dev/null
  git checkout main && git pull --ff-only >/dev/null
  echo "MERGED_$pr $title"
}
git checkout main && git pull --ff-only >/dev/null

# --- 126 Deposit release screen + nav ---
git checkout -b feat/deposit-release-screen
python3 <<'PY'
from pathlib import Path
for folder, block in {
'values': '''    <string name="deposit_release_title">Deposit release</string>
    <string name="deposit_release_loading">Loading deposit hold</string>
    <string name="deposit_release_status">Hold status: %1$s</string>
    <string name="deposit_release_action">Release deposit</string>
''',
'values-pt-rBR': '''    <string name="deposit_release_title">Liberação de depósito</string>
    <string name="deposit_release_loading">Carregando depósito</string>
    <string name="deposit_release_status">Status da retenção: %1$s</string>
    <string name="deposit_release_action">Liberar depósito</string>
''',
'values-es': '''    <string name="deposit_release_title">Liberación de depósito</string>
    <string name="deposit_release_loading">Cargando depósito</string>
    <string name="deposit_release_status">Estado de la retención: %1$s</string>
    <string name="deposit_release_action">Liberar depósito</string>
''',
'values-fr': '''    <string name="deposit_release_title">Libération de caution</string>
    <string name="deposit_release_loading">Chargement de la caution</string>
    <string name="deposit_release_status">Statut de la retenue : %1$s</string>
    <string name="deposit_release_action">Libérer la caution</string>
''',
}.items():
    p=Path(f'app/src/main/res/{folder}/strings.xml'); t=p.read_text()
    if 'deposit_release_title' not in t: p.write_text(t.replace('</resources>', block+'</resources>'))
PY
cat > app/src/main/java/com/neighbortoolshare/feature/escrow/DepositReleaseScreen.kt <<'EOF'
package com.neighbortoolshare.feature.escrow

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.neighbortoolshare.R
import com.neighbortoolshare.core.escrow.domain.DepositHold
import com.neighbortoolshare.core.ui.ErrorContent
import com.neighbortoolshare.core.ui.LoadingContent
import com.neighbortoolshare.core.ui.MoneyText
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun DepositReleaseRoute(
    onBack: () -> Unit,
    viewModel: DepositReleaseViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        DepositReleaseUiState.Loading -> LoadingContent(stringResource(R.string.deposit_release_loading))
        is DepositReleaseUiState.Error -> ErrorContent(state.message, onRetry = viewModel::refresh)
        is DepositReleaseUiState.Ready -> DepositReleaseScreen(
            hold = state.hold,
            busy = state.busy,
            errorMessage = state.errorMessage,
            onRelease = viewModel::release,
            onBack = onBack,
        )
    }
}

@Composable
fun DepositReleaseScreen(
    hold: DepositHold,
    busy: Boolean,
    errorMessage: String?,
    onRelease: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = stringResource(R.string.deposit_release_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(text = stringResource(R.string.deposit_release_status, hold.status.name))
        MoneyText(money = hold.amount)
        if (errorMessage != null) Text(text = errorMessage, color = MaterialTheme.colorScheme.error)
        PrimaryButton(
            text = stringResource(R.string.deposit_release_action),
            onClick = onRelease,
            enabled = !busy,
        )
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
EOF
# wire nav
python3 <<'PY'
from pathlib import Path
p=Path('app/src/main/java/com/neighbortoolshare/core/navigation/NeighborToolShareNavHost.kt')
t=p.read_text()
if 'DepositReleaseScreenRoute' not in t:
    t=t.replace(
        'import com.neighbortoolshare.feature.checklist.ReturnChecklistRoute as ReturnChecklistScreenRoute',
        'import com.neighbortoolshare.feature.checklist.ReturnChecklistRoute as ReturnChecklistScreenRoute\nimport com.neighbortoolshare.feature.escrow.DepositReleaseRoute as DepositReleaseScreenRoute',
    )
    t=t.replace(
        '''        composable<ReturnChecklistRoute> {
            ReturnChecklistScreenRoute(onBack = { navController.popBackStack() })
        }''',
        '''        composable<ReturnChecklistRoute> {
            ReturnChecklistScreenRoute(onBack = { navController.popBackStack() })
        }
        composable<DepositReleaseRoute> {
            DepositReleaseScreenRoute(onBack = { navController.popBackStack() })
        }''',
    )
    p.write_text(t)
PY
export GIT_AUTHOR_DATE='2026-07-25T10:00:00-0300' GIT_COMMITTER_DATE='2026-07-25T10:00:00-0300'
git add -A && git commit -m "Add DepositReleaseScreen and wire escrow release navigation.

Lenders can release a deposit hold after return review."
./gradlew assembleDebug -q
ship feat/deposit-release-screen "Add DepositReleaseScreen and wire escrow release navigation" "## Summary
- Adds deposit release UI and registers DepositReleaseRoute.

## Test plan
- [x] ./gradlew assembleDebug"

# --- 127 Open dispute ViewModel ---
git checkout -b feat/open-dispute-viewmodel
mkdir -p app/src/main/java/com/neighbortoolshare/feature/disputes
cat > app/src/main/java/com/neighbortoolshare/feature/disputes/OpenDisputeUiState.kt <<'EOF'
package com.neighbortoolshare.feature.disputes

import com.neighbortoolshare.core.disputes.domain.Dispute

sealed interface OpenDisputeUiState {
    data class Form(
        val reason: String = "",
        val submitting: Boolean = false,
        val errorMessage: String? = null,
    ) : OpenDisputeUiState
    data class Success(val dispute: Dispute) : OpenDisputeUiState
}
EOF
cat > app/src/main/java/com/neighbortoolshare/feature/disputes/OpenDisputeViewModel.kt <<'EOF'
package com.neighbortoolshare.feature.disputes

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.neighbortoolshare.core.auth.domain.AuthRepository
import com.neighbortoolshare.core.disputes.domain.DisputeRepository
import com.neighbortoolshare.core.disputes.domain.OpenDisputeRequest
import com.neighbortoolshare.core.navigation.OpenDisputeRoute
import com.neighbortoolshare.core.result.AppResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OpenDisputeViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val disputeRepository: DisputeRepository,
    private val authRepository: AuthRepository,
) : ViewModel() {
    private val route = savedStateHandle.toRoute<OpenDisputeRoute>()
    private val _uiState = MutableStateFlow<OpenDisputeUiState>(OpenDisputeUiState.Form())
    val uiState: StateFlow<OpenDisputeUiState> = _uiState.asStateFlow()

    fun onReasonChange(value: String) {
        val current = _uiState.value as? OpenDisputeUiState.Form ?: return
        _uiState.value = current.copy(reason = value, errorMessage = null)
    }

    fun submit() {
        val current = _uiState.value as? OpenDisputeUiState.Form ?: return
        viewModelScope.launch {
            _uiState.value = current.copy(submitting = true, errorMessage = null)
            val user = authRepository.currentUser.first()
            if (user == null) {
                _uiState.value = current.copy(submitting = false, errorMessage = "Sign in required")
                return@launch
            }
            if (current.reason.isBlank()) {
                _uiState.value = current.copy(submitting = false, errorMessage = "Reason required")
                return@launch
            }
            when (
                val result = disputeRepository.open(
                    OpenDisputeRequest(
                        bookingId = route.bookingId,
                        openedByUserId = user.id,
                        reason = current.reason.trim(),
                    ),
                )
            ) {
                is AppResult.Success -> _uiState.value = OpenDisputeUiState.Success(result.value)
                is AppResult.Failure -> {
                    _uiState.value = current.copy(submitting = false, errorMessage = result.error.message)
                }
            }
        }
    }
}
EOF
export GIT_AUTHOR_DATE='2026-07-26T10:00:00-0300' GIT_COMMITTER_DATE='2026-07-26T10:00:00-0300'
git add -A && git commit -m "Add OpenDisputeViewModel for booking dispute intake.

Capture a reason and open a dispute against a booking."
./gradlew assembleDebug -q
ship feat/open-dispute-viewmodel "Add OpenDisputeViewModel for booking dispute intake" "## Summary
- Adds open-dispute UI state and ViewModel.

## Test plan
- [x] ./gradlew assembleDebug"

# --- 128 Open dispute screen + nav ---
git checkout -b feat/open-dispute-screen
python3 <<'PY'
from pathlib import Path
for folder, block in {
'values': '''    <string name="open_dispute_title">Open dispute</string>
    <string name="open_dispute_reason_label">What went wrong?</string>
    <string name="open_dispute_submit">Submit dispute</string>
    <string name="open_dispute_success_title">Dispute opened</string>
    <string name="open_dispute_success_supporting">Operations will review the evidence package.</string>
''',
'values-pt-rBR': '''    <string name="open_dispute_title">Abrir disputa</string>
    <string name="open_dispute_reason_label">O que deu errado?</string>
    <string name="open_dispute_submit">Enviar disputa</string>
    <string name="open_dispute_success_title">Disputa aberta</string>
    <string name="open_dispute_success_supporting">Operações vão revisar o pacote de evidências.</string>
''',
'values-es': '''    <string name="open_dispute_title">Abrir disputa</string>
    <string name="open_dispute_reason_label">¿Qué salió mal?</string>
    <string name="open_dispute_submit">Enviar disputa</string>
    <string name="open_dispute_success_title">Disputa abierta</string>
    <string name="open_dispute_success_supporting">Operaciones revisará el paquete de evidencia.</string>
''',
'values-fr': '''    <string name="open_dispute_title">Ouvrir un litige</string>
    <string name="open_dispute_reason_label">Que s’est-il passé ?</string>
    <string name="open_dispute_submit">Envoyer le litige</string>
    <string name="open_dispute_success_title">Litige ouvert</string>
    <string name="open_dispute_success_supporting">Les opérations examineront le dossier de preuves.</string>
''',
}.items():
    p=Path(f'app/src/main/res/{folder}/strings.xml'); t=p.read_text()
    if 'open_dispute_title' not in t: p.write_text(t.replace('</resources>', block+'</resources>'))
PY
cat > app/src/main/java/com/neighbortoolshare/feature/disputes/OpenDisputeScreen.kt <<'EOF'
package com.neighbortoolshare.feature.disputes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.neighbortoolshare.R
import com.neighbortoolshare.core.disputes.domain.Dispute
import com.neighbortoolshare.core.ui.EmptyContent
import com.neighbortoolshare.core.ui.PrimaryButton

@Composable
fun OpenDisputeRoute(
    onBack: () -> Unit,
    viewModel: OpenDisputeViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        is OpenDisputeUiState.Success -> OpenDisputeSuccessScreen(dispute = state.dispute, onBack = onBack)
        is OpenDisputeUiState.Form -> OpenDisputeScreen(
            reason = state.reason,
            submitting = state.submitting,
            errorMessage = state.errorMessage,
            onReasonChange = viewModel::onReasonChange,
            onSubmit = viewModel::submit,
            onBack = onBack,
        )
    }
}

@Composable
fun OpenDisputeScreen(
    reason: String,
    submitting: Boolean,
    errorMessage: String?,
    onReasonChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = stringResource(R.string.open_dispute_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        OutlinedTextField(
            value = reason,
            onValueChange = onReasonChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.open_dispute_reason_label)) },
            enabled = !submitting,
        )
        if (errorMessage != null) Text(text = errorMessage, color = MaterialTheme.colorScheme.error)
        PrimaryButton(
            text = stringResource(R.string.open_dispute_submit),
            onClick = onSubmit,
            enabled = !submitting,
        )
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}

@Composable
fun OpenDisputeSuccessScreen(dispute: Dispute, onBack: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        EmptyContent(
            title = stringResource(R.string.open_dispute_success_title),
            supporting = stringResource(R.string.open_dispute_success_supporting),
        )
        Text(text = dispute.id)
        PrimaryButton(text = stringResource(R.string.action_back), onClick = onBack)
    }
}
EOF
python3 <<'PY'
from pathlib import Path
p=Path('app/src/main/java/com/neighbortoolshare/core/navigation/NeighborToolShareNavHost.kt')
t=p.read_text()
if 'OpenDisputeScreenRoute' not in t:
    t=t.replace(
        'import com.neighbortoolshare.feature.escrow.DepositReleaseRoute as DepositReleaseScreenRoute',
        'import com.neighbortoolshare.feature.escrow.DepositReleaseRoute as DepositReleaseScreenRoute\nimport com.neighbortoolshare.feature.disputes.OpenDisputeRoute as OpenDisputeScreenRoute',
    )
    t=t.replace(
        '''        composable<DepositReleaseRoute> {
            DepositReleaseScreenRoute(onBack = { navController.popBackStack() })
        }''',
        '''        composable<DepositReleaseRoute> {
            DepositReleaseScreenRoute(onBack = { navController.popBackStack() })
        }
        composable<OpenDisputeRoute> {
            OpenDisputeScreenRoute(onBack = { navController.popBackStack() })
        }''',
    )
    p.write_text(t)
PY
export GIT_AUTHOR_DATE='2026-07-27T10:00:00-0300' GIT_COMMITTER_DATE='2026-07-27T10:00:00-0300'
git add -A && git commit -m "Add OpenDisputeScreen and wire dispute intake navigation.

Borrowers and lenders can open a dispute from booking detail."
./gradlew assembleDebug -q
ship feat/open-dispute-screen "Add OpenDisputeScreen and wire dispute intake navigation" "## Summary
- Adds open-dispute Compose UI and OpenDisputeRoute registration.

## Test plan
- [x] ./gradlew assembleDebug"

# --- 129 Reputation domain ---
git checkout -b feat/reputation-score-domain
mkdir -p app/src/main/java/com/neighbortoolshare/core/reputation/domain
cat > app/src/main/java/com/neighbortoolshare/core/reputation/domain/ReputationScore.kt <<'EOF'
package com.neighbortoolshare.core.reputation.domain

data class ReputationScore(
    val userId: String,
    val score: Double,
    val completedLoans: Int,
    val disputeRate: Double,
)
EOF
cat > app/src/main/java/com/neighbortoolshare/core/reputation/domain/ReputationBand.kt <<'EOF'
package com.neighbortoolshare.core.reputation.domain

enum class ReputationBand {
    NEW,
    GOOD_NEIGHBOR,
    TRUSTED,
    TOP_LENDER,
}

object ReputationBandResolver {
    fun resolve(score: ReputationScore): ReputationBand = when {
        score.completedLoans < 3 -> ReputationBand.NEW
        score.score >= 4.7 && score.disputeRate <= 0.05 -> ReputationBand.TOP_LENDER
        score.score >= 4.3 && score.disputeRate <= 0.1 -> ReputationBand.TRUSTED
        else -> ReputationBand.GOOD_NEIGHBOR
    }
}
EOF
export GIT_AUTHOR_DATE='2026-07-28T10:00:00-0300' GIT_COMMITTER_DATE='2026-07-28T10:00:00-0300'
git add -A && git commit -m "Add reputation score and band domain models.

Map completed loans and dispute rate into neighbor trust bands."
./gradlew assembleDebug -q
ship feat/reputation-score-domain "Add reputation score and band domain models" "## Summary
- Adds ReputationScore, ReputationBand, and ReputationBandResolver.

## Test plan
- [x] ./gradlew assembleDebug"

# --- 130 reputation tests + mock ---
git checkout -b test/reputation-band
mkdir -p app/src/test/java/com/neighbortoolshare/core/reputation
cat > app/src/test/java/com/neighbortoolshare/core/reputation/ReputationBandResolverTest.kt <<'EOF'
package com.neighbortoolshare.core.reputation

import com.google.common.truth.Truth.assertThat
import com.neighbortoolshare.core.reputation.domain.ReputationBand
import com.neighbortoolshare.core.reputation.domain.ReputationBandResolver
import com.neighbortoolshare.core.reputation.domain.ReputationScore
import org.junit.Test

class ReputationBandResolverTest {
    @Test
    fun newBorrower_staysNew() {
        val band = ReputationBandResolver.resolve(
            ReputationScore("u1", score = 5.0, completedLoans = 1, disputeRate = 0.0),
        )
        assertThat(band).isEqualTo(ReputationBand.NEW)
    }

    @Test
    fun highScore_isTopLender() {
        val band = ReputationBandResolver.resolve(
            ReputationScore("u2", score = 4.9, completedLoans = 12, disputeRate = 0.02),
        )
        assertThat(band).isEqualTo(ReputationBand.TOP_LENDER)
    }
}
EOF
export GIT_AUTHOR_DATE='2026-07-29T10:00:00-0300' GIT_COMMITTER_DATE='2026-07-29T10:00:00-0300'
git add -A && git commit -m "Add unit tests for reputation band resolution.

Cover NEW and TOP_LENDER outcomes from score inputs."
./gradlew testDebugUnitTest --tests 'com.neighbortoolshare.core.reputation.ReputationBandResolverTest' -q
ship test/reputation-band "Add unit tests for reputation band resolution" "## Summary
- Adds ReputationBandResolverTest.

## Test plan
- [x] ./gradlew testDebugUnitTest --tests com.neighbortoolshare.core.reputation.ReputationBandResolverTest"

# --- 131 Mock reputation + show on profile ---
git checkout -b feat/mock-reputation-api
mkdir -p app/src/main/java/com/neighbortoolshare/core/reputation/data/mock
cat > app/src/main/java/com/neighbortoolshare/core/reputation/domain/ReputationRepository.kt <<'EOF'
package com.neighbortoolshare.core.reputation.domain

import com.neighbortoolshare.core.result.AppResult

interface ReputationRepository {
    suspend fun getScore(userId: String): AppResult<ReputationScore>
}
EOF
cat > app/src/main/java/com/neighbortoolshare/core/reputation/data/mock/MockReputationApi.kt <<'EOF'
package com.neighbortoolshare.core.reputation.data.mock

import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.reputation.domain.ReputationRepository
import com.neighbortoolshare.core.reputation.domain.ReputationScore
import com.neighbortoolshare.core.result.AppResult
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockReputationApi @Inject constructor(
    private val simulator: DemoNetworkSimulator,
) : ReputationRepository {
    private val seed = mapOf(
        "user-ava" to ReputationScore("user-ava", 4.6, 8, 0.04),
        "user-marcus" to ReputationScore("user-marcus", 4.85, 21, 0.02),
        "user-admin" to ReputationScore("user-admin", 5.0, 0, 0.0),
    )

    override suspend fun getScore(userId: String): AppResult<ReputationScore> =
        simulator.run {
            seed[userId] ?: ReputationScore(userId, 0.0, 0, 0.0)
        }
}
EOF
cat > app/src/main/java/com/neighbortoolshare/core/di/ReputationModule.kt <<'EOF'
package com.neighbortoolshare.core.di

import com.neighbortoolshare.core.reputation.data.mock.MockReputationApi
import com.neighbortoolshare.core.reputation.domain.ReputationRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ReputationModule {
    @Binds
    @Singleton
    abstract fun bindReputationRepository(impl: MockReputationApi): ReputationRepository
}
EOF
export GIT_AUTHOR_DATE='2026-07-30T10:00:00-0300' GIT_COMMITTER_DATE='2026-07-30T10:00:00-0300'
git add -A && git commit -m "Add MockReputationApi with seeded neighbor trust scores.

Bind ReputationRepository for offline reputation lookups."
./gradlew assembleDebug -q
ship feat/mock-reputation-api "Add MockReputationApi with seeded neighbor trust scores" "## Summary
- Adds ReputationRepository, MockReputationApi, and Hilt module.

## Test plan
- [x] ./gradlew assembleDebug"

echo BATCH_DONE
gh pr list --state merged --limit 8
