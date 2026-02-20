package com.sovesky.doineedajacket.core.usecases

import com.sovesky.doineedajacket.core.domain.VolumeProbabilityPair
import com.sovesky.doineedajacket.core.domain.Weather
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

val firstTimestamp: LocalDateTime = LocalDateTime.of(2015, 10, 1, 6, 2, 0, 0)

fun mockWarmAndDryWeatherResponse(
    overriddenCurrentTemperature: Double = 21.0,
    overriddenHourlyTemperatures: List<Double> = emptyList(),
    overriddenHourlyPrecipitation: List<VolumeProbabilityPair> = emptyList(),
): Weather =
    Weather(
        apparentTemperatureHourly = defaultHourlyTemperatureMap(overriddenHourlyTemperatures),
        currentApparentTemperature = overriddenCurrentTemperature,
        precipitationHourly = defaultHourlyPrecipitationMap(overriddenHourlyPrecipitation),
        timestamp = firstTimestamp,
    )

/*
Building a fake map of hourly temperatures.
Input allows to extend the map.
 */
private fun defaultHourlyTemperatureMap(input: List<Double>): Map<LocalDateTime, Double> {
    val result = mutableMapOf<LocalDateTime, Double>()

    if (input.isEmpty()) {
        val temp =
            listOf(
                Pair(firstTimestamp, 21.0),
                Pair(firstTimestamp.plus(1, ChronoUnit.HOURS), 21.1),
                Pair(firstTimestamp.plus(2, ChronoUnit.HOURS), 21.2),
                Pair(firstTimestamp.plus(3, ChronoUnit.HOURS), 21.3),
                Pair(firstTimestamp.plus(4, ChronoUnit.HOURS), 21.4),
                Pair(firstTimestamp.plus(5, ChronoUnit.HOURS), 21.5),
                Pair(firstTimestamp.plus(6, ChronoUnit.HOURS), 21.6),
                Pair(firstTimestamp.plus(7, ChronoUnit.HOURS), 21.7),
                Pair(firstTimestamp.plus(8, ChronoUnit.HOURS), 21.8),
                Pair(firstTimestamp.plus(9, ChronoUnit.HOURS), 21.9),
            )
        result.putAll(temp)
    } else {
        input.forEachIndexed { i, v -> result[firstTimestamp.plus(i.toLong(), ChronoUnit.HOURS)] = v }
    }
    return result
}

/*
Building a fake map of hourly precipitatio volume and probability.
Input allows to extend the map.
 */
private fun defaultHourlyPrecipitationMap(input: List<VolumeProbabilityPair>): Map<LocalDateTime, VolumeProbabilityPair> {
    val result = mutableMapOf<LocalDateTime, VolumeProbabilityPair>()

    if (input.isEmpty()) {
        val temp =
            listOf(
                Pair(firstTimestamp, VolumeProbabilityPair(0.0, 0.4)),
                Pair(firstTimestamp.plus(1, ChronoUnit.HOURS), VolumeProbabilityPair(0.0, 0.4)),
                Pair(firstTimestamp.plus(2, ChronoUnit.HOURS), VolumeProbabilityPair(0.1, 0.4)),
                Pair(firstTimestamp.plus(3, ChronoUnit.HOURS), VolumeProbabilityPair(0.2, 0.4)),
                Pair(firstTimestamp.plus(4, ChronoUnit.HOURS), VolumeProbabilityPair(0.3, 0.4)),
                Pair(firstTimestamp.plus(5, ChronoUnit.HOURS), VolumeProbabilityPair(0.4, 0.4)),
                Pair(firstTimestamp.plus(6, ChronoUnit.HOURS), VolumeProbabilityPair(0.5, 0.4)),
                Pair(firstTimestamp.plus(7, ChronoUnit.HOURS), VolumeProbabilityPair(0.6, 0.4)),
                Pair(firstTimestamp.plus(8, ChronoUnit.HOURS), VolumeProbabilityPair(0.7, 0.4)),
                Pair(firstTimestamp.plus(9, ChronoUnit.HOURS), VolumeProbabilityPair(0.8, 0.4)),
            )
        result.putAll(temp)
    } else {
        input.forEachIndexed { i, v -> result[firstTimestamp.plus(i.toLong(), ChronoUnit.HOURS)] = v }
    }
    return result
}
