package com.sovesky.doineedajacket.core.domain

import java.time.LocalDateTime

data class Weather(
    val apparentTemperatureHourly: Map<LocalDateTime, Double>,
    val precipitationHourly: Map<LocalDateTime, VolumeProbabilityPair>,
    val currentApparentTemperature: Double,
    val timestamp: LocalDateTime,
)

data class VolumeProbabilityPair(
    val volume: Double,
    val probability: Double,
)
