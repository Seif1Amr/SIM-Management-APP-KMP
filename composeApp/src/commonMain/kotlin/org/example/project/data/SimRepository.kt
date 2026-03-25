package org.example.project.data

import org.example.project.models.*

class SimRepository {
    fun getSimInfo() = SimInfo(
        carrierName = "Turbo Telecom",
        phoneNumber = "+1 (555) 012-3456"
    )

    fun getUsage() = Usage(
        remainingMinutes = 450,
        totalMinutes = 1000,
        remainingDataGb = 12.5,
        totalDataGb = 20.0
    )

    fun getOffers() = listOf(
        Offer("1", "Daily 1GB", "Get 1GB for 24 hours", "$1.99", OfferCategory.DAILY),
        Offer("2", "Monthly Super", "10GB + 500 mins", "$19.99", OfferCategory.MONTHLY),
        Offer("3", "Yearly Saver", "120GB + Unlimited mins", "$199.99", OfferCategory.YEARLY),
        Offer("4", "Global Roaming", "1GB International Data", "$25.00", OfferCategory.INTERNATIONAL),
        Offer("5", "Weekend Pass", "Unlimited Data for 48h", "$5.99", OfferCategory.DAILY)
    )
}
