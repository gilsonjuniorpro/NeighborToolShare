package com.neighbortoolshare.core.result

/**
 * Domain and infrastructure errors returned across mock API boundaries.
 */
sealed class AppError {
    abstract val message: String

    data class Network(
        override val message: String = "Network unavailable",
        val timedOut: Boolean = false,
    ) : AppError()

    data class NotFound(
        override val message: String = "Resource not found",
        val resourceId: String? = null,
    ) : AppError()

    data class Validation(
        override val message: String,
        val field: String? = null,
    ) : AppError()

    data class Conflict(
        override val message: String,
        val code: String? = null,
    ) : AppError()

    data class Unauthorized(
        override val message: String = "Unauthorized",
    ) : AppError()

    data class Unknown(
        override val message: String = "Unexpected error",
        val causeMessage: String? = null,
    ) : AppError()

    /** Tool catalog / booking / escrow domain failures. */
    sealed class Domain(
        override val message: String,
        open val code: String,
    ) : AppError() {
        data object ItemUnavailable : Domain(
            message = "Item is not available for the requested window",
            code = "item_unavailable",
        )

        data object SlotConflict : Domain(
            message = "Requested time slot conflicts with an existing booking",
            code = "slot_conflict",
        )

        data object BorrowerNotVerified : Domain(
            message = "Borrower verification is insufficient for this item risk level",
            code = "borrower_not_verified",
        )

        data object DepositAuthorizationFailed : Domain(
            message = "Deposit authorization was declined",
            code = "deposit_authorization_failed",
        )

        data object DepositReleaseTimeout : Domain(
            message = "Deposit auto-release policy applied after lender timeout",
            code = "deposit_release_timeout",
        )

        data object ChecklistIncomplete : Domain(
            message = "Checklist is incomplete",
            code = "checklist_incomplete",
        )

        data object InvalidBookingTransition : Domain(
            message = "Invalid booking state transition",
            code = "invalid_booking_transition",
        )

        data object ReturnOverdue : Domain(
            message = "Return is overdue",
            code = "return_overdue",
        )

        data object DisputeAlreadyOpen : Domain(
            message = "A dispute is already open for this booking",
            code = "dispute_already_open",
        )

        data object PayoutBlockedByDispute : Domain(
            message = "Payout is blocked while a dispute is open",
            code = "payout_blocked_while_dispute_open",
        )

        data object QuoteStale : Domain(
            message = "Price or availability changed since the quote; review required",
            code = "quote_stale",
        )

        data object ProhibitedCategory : Domain(
            message = "Item category is prohibited",
            code = "prohibited_category",
        )
    }
}
