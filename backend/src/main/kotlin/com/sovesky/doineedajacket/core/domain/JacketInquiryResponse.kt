package com.sovesky.doineedajacket.core.domain

class JacketInquiryResponse(
    val response: Boolean,
    val longitude: String,
    val latitude: String,
    val precipitationRating: PrecipitationRating,
    val temperatureRating: TemperatureRating,
)

enum class PrecipitationRating {
    NONE,
    LOW,
    HIGH,
}

enum class TemperatureRating {
    VERYLOW,
    LOW,
    MEDIUM,
    HIGH,
}

val decisionMap =
    mapOf(
        Pair(PrecipitationRating.NONE, TemperatureRating.VERYLOW) to true,
        Pair(PrecipitationRating.NONE, TemperatureRating.LOW) to true,
        Pair(PrecipitationRating.NONE, TemperatureRating.MEDIUM) to false,
        Pair(PrecipitationRating.NONE, TemperatureRating.HIGH) to false,
        Pair(PrecipitationRating.LOW, TemperatureRating.VERYLOW) to true,
        Pair(PrecipitationRating.LOW, TemperatureRating.LOW) to true,
        Pair(PrecipitationRating.LOW, TemperatureRating.MEDIUM) to true,
        Pair(PrecipitationRating.LOW, TemperatureRating.HIGH) to true,
        Pair(PrecipitationRating.HIGH, TemperatureRating.VERYLOW) to true,
        Pair(PrecipitationRating.HIGH, TemperatureRating.LOW) to true,
        Pair(PrecipitationRating.HIGH, TemperatureRating.MEDIUM) to true,
        Pair(PrecipitationRating.HIGH, TemperatureRating.HIGH) to true,
    )
