package org.example.project.models

data class SimInfo(
    val carrierName: String,
    val phoneNumber: String
)

data class Usage(
    val remainingMinutes: Int,
    val totalMinutes: Int,
    val remainingDataGb: Double,
    val totalDataGb: Double
) {
    val minutesProgress: Float get() = if (totalMinutes > 0) remainingMinutes.toFloat() / totalMinutes else 0f
    val dataProgress: Float get() = if (totalDataGb > 0) (remainingDataGb / totalDataGb).toFloat() else 0f
}

data class Offer(
    val id: String,
    val title: String,
    val description: String,
    val price: String,
    val category: OfferCategory
)

enum class OfferCategory {
    DAILY, MONTHLY, YEARLY, INTERNATIONAL
}
