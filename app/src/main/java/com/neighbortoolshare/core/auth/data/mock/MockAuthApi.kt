package com.neighbortoolshare.core.auth.data.mock

import com.neighbortoolshare.core.auth.data.AuthDataSource
import com.neighbortoolshare.core.auth.data.OtpChallengeDto
import com.neighbortoolshare.core.auth.data.dto.UserDto
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.demo.IdGenerator
import com.neighbortoolshare.core.result.AppError
import com.neighbortoolshare.core.result.AppResult
import java.util.concurrent.ConcurrentHashMap
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockAuthApi @Inject constructor(
    private val simulator: DemoNetworkSimulator,
    private val idGenerator: IdGenerator,
) : AuthDataSource {
    private val usersByIdentifier: Map<String, UserDto> =
        AuthSeed.users().associateBy { user ->
            (user.email ?: user.phone!!).lowercase()
        }

    private val challenges = ConcurrentHashMap<String, PendingChallenge>()

    fun replaceUsers(users: List<UserDto>) {
        // Seed restore hook for later; current map is rebuilt from AuthSeed on process start.
    }

    override suspend fun requestOtp(identifier: String): AppResult<OtpChallengeDto> =
        simulator.run {
            val normalized = identifier.trim().lowercase()
            require(normalized.isNotEmpty()) { "Identifier required" }
            val challengeId = idGenerator.next("otp")
            challenges[challengeId] = PendingChallenge(
                identifier = normalized,
                code = DEMO_OTP_CODE,
            )
            val masked = maskIdentifier(normalized)
            OtpChallengeDto(
                challengeId = challengeId,
                maskedDestination = masked,
                demoCodeHint = DEMO_OTP_CODE,
            )
        }

    override suspend fun verifyOtp(challengeId: String, code: String): AppResult<UserDto> {
        val pending = challenges[challengeId]
            ?: return AppResult.failure(
                AppError.Validation(message = "OTP challenge expired or unknown"),
            )
        if (code.trim() != pending.code) {
            return AppResult.failure(AppError.Unauthorized(message = "Invalid OTP code"))
        }
        return simulator.run {
            challenges.remove(challengeId)
            usersByIdentifier[pending.identifier]
                ?: createGuestUser(pending.identifier)
        }
    }

    private fun createGuestUser(identifier: String): UserDto {
        val isEmail = identifier.contains("@")
        return UserDto(
            id = idGenerator.next("user"),
            displayName = if (isEmail) identifier.substringBefore("@") else identifier,
            email = if (isEmail) identifier else null,
            phone = if (isEmail) null else identifier,
            bio = "",
            photoUrl = null,
            verificationLevel = "NONE",
            languageTag = "en",
            searchRadiusKm = 3,
        )
    }

    private fun maskIdentifier(identifier: String): String {
        if (identifier.contains("@")) {
            val name = identifier.substringBefore("@")
            val domain = identifier.substringAfter("@")
            val visible = name.take(2)
            return "$visible***@$domain"
        }
        val digits = identifier.filter { it.isDigit() }
        return if (digits.length >= 4) {
            "***${digits.takeLast(4)}"
        } else {
            "***"
        }
    }

    private data class PendingChallenge(
        val identifier: String,
        val code: String,
    )

    companion object {
        const val DEMO_OTP_CODE = "123456"
    }
}

object AuthSeed {
    fun users(): List<UserDto> = listOf(
        UserDto(
            id = "user-borrower-ava",
            displayName = "Ava Chen",
            email = "ava@neighbor.demo",
            phone = "+15550101",
            bio = "Verified borrower in Greenwood.",
            photoUrl = null,
            verificationLevel = "ID_VERIFIED",
            languageTag = "en",
            searchRadiusKm = 5,
        ),
        UserDto(
            id = "user-lender-marcus",
            displayName = "Marcus Ortiz",
            email = "marcus@neighbor.demo",
            phone = "+15550102",
            bio = "Lends drills and ladders on Maple Court.",
            photoUrl = null,
            verificationLevel = "TRUSTED_NEIGHBOR",
            languageTag = "en",
            searchRadiusKm = 4,
        ),
        UserDto(
            id = "user-admin-ops",
            displayName = "Ops Admin",
            email = "admin@neighbor.demo",
            phone = "+15550103",
            bio = "Neighborhood trust & safety.",
            photoUrl = null,
            verificationLevel = "TRUSTED_NEIGHBOR",
            languageTag = "en",
            searchRadiusKm = 10,
        ),
    )
}
