package com.neighbortoolshare.core.demo.domain

/**
 * Maps a presentation scenario to a short operator hint shown in demo ops UI.
 */
object DemoScenarioApplier {
    fun operatorHint(scenario: DemoScenario): String = when (scenario) {
        DemoScenario.HAPPY_PATH -> "Walk borrower request to lender confirm, pickup, return, and deposit release."
        DemoScenario.LENDER_REFUSES -> "Leave booking PENDING and demonstrate lender refusal / cancel path."
        DemoScenario.NO_SHOW -> "Confirm booking then skip pickup to show no-show handling."
        DemoScenario.DEPOSIT_DECLINE -> "Force deposit authorization failure before ACTIVE."
        DemoScenario.DAMAGE_ON_RETURN -> "Complete return checklist with damageReported=true."
        DemoScenario.AUTO_RELEASE -> "Hold deposit without lender review past 48h policy window."
        DemoScenario.OVERDUE_RETURN -> "Keep booking ACTIVE past endAt to trigger overdue."
        DemoScenario.PAUSED_ITEM -> "Pause a published listing so discovery hides it."
        DemoScenario.UNVERIFIED_BLOCK -> "Sign in as unverified borrower and attempt high-risk booking."
    }
}
