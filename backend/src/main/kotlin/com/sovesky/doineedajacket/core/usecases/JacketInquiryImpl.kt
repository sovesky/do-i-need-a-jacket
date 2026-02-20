package com.sovesky.doineedajacket.core.usecases

import com.sovesky.doineedajacket.configs.DoINeedAJacketProperties
import com.sovesky.doineedajacket.core.dataproviders.GetWeatherApi
import com.sovesky.doineedajacket.core.domain.JacketInquiryResponse
import com.sovesky.doineedajacket.core.domain.PrecipitationRating
import com.sovesky.doineedajacket.core.domain.TemperatureRating
import com.sovesky.doineedajacket.core.domain.VolumeProbabilityPair
import com.sovesky.doineedajacket.core.domain.Weather
import com.sovesky.doineedajacket.core.domain.decisionMap
import com.sovesky.doineedajacket.dataproviders.persistence.TemperatureLogs
import com.sovesky.doineedajacket.dataproviders.persistence.TemperatureLogsRepository
import org.slf4j.LoggerFactory
import org.springframework.data.geo.Point
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

@Service
class JacketInquiryImpl(
    private val getWeatherApi: GetWeatherApi,
    private val temperatureLogsRepository: TemperatureLogsRepository,
    private val appProperties: DoINeedAJacketProperties,
) : JacketInquiry {
    private val logger = LoggerFactory.getLogger(javaClass)

    @Transactional
    override fun doJacketInquiry(
        x: Double,
        y: Double,
    ): JacketInquiryResponse {
        val point = Point(x.format(appProperties.geolocationPrecision), y.format(appProperties.geolocationPrecision))
        val cacheHit = getFromCache(point)?.also { logger.debug("CACHE HIT") }
        val weather =
            cacheHit ?: getWeatherApi.getByPoint(point).also {
                saveToCache(point, it)
                logger.debug("CACHE MISS")
            } // TODO make persistence async to unblock checks below
        return prepareResult(weather, x, y)
    }

    private fun getFromCache(point: Point): Weather? =
        temperatureLogsRepository.findByCoordinatesAndTime(point.x, point.y, LocalDateTime.now())?.temperature

    private fun saveToCache(
        point: Point,
        weather: Weather,
    ) = temperatureLogsRepository.save(TemperatureLogs.from(point, weather))

    private fun prepareResult(
        weather: Weather,
        longitude: Double,
        latitude: Double,
    ): JacketInquiryResponse {
        val precipitationRating = calculatePrecipitationRating(weather)
        val temperatureRating = calculateTemperatureRating(weather)
        return JacketInquiryResponse(
            response =
                decisionMap[Pair(precipitationRating, temperatureRating)]
                    ?: throw IllegalStateException("Unexpected precipitation/temperature combination"),
            longitude = longitude.toString(),
            latitude = latitude.toString(),
            precipitationRating = precipitationRating,
            temperatureRating = temperatureRating,
        )
    }

    private fun calculatePrecipitationRating(weather: Weather): PrecipitationRating =
        when {
            isHighPrecipitationExpected(weather.precipitationHourly) -> PrecipitationRating.HIGH
            isLowPrecipitationExpected(weather.precipitationHourly) -> PrecipitationRating.LOW
            isNoPrecipitationExpected(weather.precipitationHourly) -> PrecipitationRating.NONE
            else -> throw IllegalStateException("Precipitation not within expected ranges!")
        }

    private fun isNoPrecipitationExpected(precipitationHourly: Map<LocalDateTime, VolumeProbabilityPair>): Boolean =
        precipitationHourly.filter { it.value.probability > 0.3 && it.value.volume >= 1 }.count() == 0

    private fun isLowPrecipitationExpected(precipitationHourly: Map<LocalDateTime, VolumeProbabilityPair>): Boolean =
        precipitationHourly.filter { it.value.probability > 0.3 && it.value.volume >= 1 && it.value.volume < 2 }.count() > 0

    private fun isHighPrecipitationExpected(precipitationHourly: Map<LocalDateTime, VolumeProbabilityPair>): Boolean =
        precipitationHourly.filter { it.value.probability > 0.3 && it.value.volume >= 2 }.count() > 0

    private fun calculateTemperatureRating(weather: Weather): TemperatureRating {
        var minTemp = weather.apparentTemperatureHourly.minOf { it.value }
        if (minTemp > weather.currentApparentTemperature) {
            minTemp = weather.currentApparentTemperature
        }
        return when {
            minTemp >= 24 -> TemperatureRating.HIGH
            minTemp in 20.0..<24.0 -> TemperatureRating.MEDIUM
            minTemp in 10.0..<20.0 -> TemperatureRating.LOW
            minTemp < 10 -> TemperatureRating.VERYLOW
            else -> throw IllegalStateException("Temperature not within expected range!")
        }
    }
}

fun Double.format(precision: Int) = "%.${precision}f".format(this).toDouble()
