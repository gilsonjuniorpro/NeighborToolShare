package com.neighbortoolshare.core.wallet.data.mock

import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.money.Money
import com.neighbortoolshare.core.result.AppError
import com.neighbortoolshare.core.result.AppResult
import com.neighbortoolshare.core.wallet.domain.WalletBalance
import com.neighbortoolshare.core.wallet.domain.WalletRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockWalletApi @Inject constructor(
    private val simulator: DemoNetworkSimulator,
) : WalletRepository {
    @Volatile
    private var balances: Map<String, WalletBalance> = mapOf(
        "user-marcus" to WalletBalance(
            userId = "user-marcus",
            available = Money.usd(12_500),
            pendingPayout = Money.usd(0),
        ),
    )

    override suspend fun getBalance(userId: String): AppResult<WalletBalance> =
        simulator.run {
            balances[userId] ?: WalletBalance(userId, Money.usd(0), Money.usd(0))
        }

    override suspend fun requestPayout(userId: String, amount: Money): AppResult<WalletBalance> {
        val current = balances[userId] ?: WalletBalance(userId, Money.usd(0), Money.usd(0))
        if (amount.amountMinor <= 0 || amount.amountMinor > current.available.amountMinor) {
            return AppResult.failure(AppError.Validation(message = "Invalid payout amount", field = "amount"))
        }
        return simulator.run {
            val updated = current.copy(
                available = current.available - amount,
                pendingPayout = current.pendingPayout + amount,
            )
            balances = balances + (userId to updated)
            updated
        }
    }
}
