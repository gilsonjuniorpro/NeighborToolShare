package com.neighbortoolshare.core.address.data.mock

import com.neighbortoolshare.core.address.domain.Address
import com.neighbortoolshare.core.address.domain.AddressPrivacyView
import com.neighbortoolshare.core.address.domain.AddressRepository
import com.neighbortoolshare.core.demo.DemoNetworkSimulator
import com.neighbortoolshare.core.demo.IdGenerator
import com.neighbortoolshare.core.result.AppResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import java.util.concurrent.ConcurrentHashMap
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockAddressApi @Inject constructor(
    private val simulator: DemoNetworkSimulator,
    private val idGenerator: IdGenerator,
) : AddressRepository {
    private val byUser = ConcurrentHashMap<String, MutableStateFlow<List<Address>>>()

    override fun observeAddresses(userId: String): Flow<List<Address>> =
        storeFor(userId)

    override suspend fun listSeededPins(): AppResult<List<Address>> =
        simulator.run { AddressSeed.pins() }

    override suspend fun saveAddress(userId: String, address: Address): AppResult<Address> =
        simulator.run {
            val stored = if (address.id.isBlank()) {
                address.copy(id = idGenerator.next("addr"))
            } else {
                address
            }
            storeFor(userId).update { current ->
                current.filterNot { it.id == stored.id } + stored
            }
            stored
        }

    override fun privacyView(address: Address, bookingConfirmed: Boolean): AddressPrivacyView =
        AddressPrivacyView(
            neighborhoodLabel = address.neighborhoodLabel,
            city = address.city,
            approximateDistanceKm = null,
            exactStreetLine = if (bookingConfirmed) address.streetLine else null,
        )

    fun restoreSeed(userId: String) {
        storeFor(userId).value = AddressSeed.defaultForUser(userId)
    }

    private fun storeFor(userId: String): MutableStateFlow<List<Address>> =
        byUser.getOrPut(userId) {
            MutableStateFlow(AddressSeed.defaultForUser(userId))
        }
}

object AddressSeed {
    fun pins(): List<Address> = listOf(
        Address(
            id = "pin-greenwood",
            label = "Greenwood Ave",
            streetLine = "214 Greenwood Ave",
            neighborhoodLabel = "Greenwood Ave",
            city = "Brooklyn",
            latitude = 40.6892,
            longitude = -73.9442,
        ),
        Address(
            id = "pin-maple",
            label = "Maple Court",
            streetLine = "18 Maple Court",
            neighborhoodLabel = "Maple Court",
            city = "Brooklyn",
            latitude = 40.6781,
            longitude = -73.9442,
        ),
        Address(
            id = "pin-oak",
            label = "Oak Street",
            streetLine = "90 Oak Street",
            neighborhoodLabel = "Oak Street",
            city = "Queens",
            latitude = 40.7282,
            longitude = -73.7949,
        ),
    )

    fun defaultForUser(userId: String): List<Address> = when (userId) {
        "user-borrower-ava" -> listOf(pins()[0])
        "user-lender-marcus" -> listOf(pins()[1])
        else -> emptyList()
    }
}
