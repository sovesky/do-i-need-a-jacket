package com.sovesky.doineedajacket.dataproviders

import com.sovesky.doineedajacket.core.dataproviders.GetWeatherApi
import com.sovesky.doineedajacket.core.domain.VolumeProbabilityPair
import com.sovesky.doineedajacket.core.domain.Weather
import com.sovesky.doineedajacket.dataproviders.client.BaseWeatherAPI
import org.slf4j.LoggerFactory
import org.springframework.data.geo.Point
import org.springframework.stereotype.Component
import java.time.LocalDateTime

@Component
class GetWeatherApiImpl(
    private val baseWeatherAPI: BaseWeatherAPI,
) : GetWeatherApi {
    private val logger = LoggerFactory.getLogger(javaClass)

    override fun getByPoint(point: Point): Weather {
        val currentWeather =
            baseWeatherAPI
                .get(
                    longitude = point.x,
                    latitude = point.y,
                    hourly = "apparent_temperature,precipitation,precipitation_probability",
                    current = "apparent_temperature,precipitation",
                ).also { logger.info(it.toString()) }

        return Weather(
            apparentTemperatureHourly =
                extractNext10HourSampleOfTemperature(
                    hours = currentWeather.hourly.time,
                    temperatures = currentWeather.hourly.apparentTemperature,
                ),
            precipitationHourly =
                extractNext10HourSampleOfPrecipitation(
                    hours = currentWeather.hourly.time,
                    precipitationVolume = currentWeather.hourly.precipitation,
                    precipitationProbability = currentWeather.hourly.precipitationProbability,
                ),
            currentApparentTemperature = currentWeather.current.apparentTemperature!!,
            timestamp = currentWeather.current.time.let { convertStringToLocalDateTime(it!!) },
        )
    }

    private fun convertStringToLocalDateTime(timestamp: String): LocalDateTime = LocalDateTime.parse(timestamp)

    private fun extractNext10HourSampleOfTemperature(
        hours: List<String>,
        temperatures: List<Double>,
    ): Map<LocalDateTime, Double> {
        check(hours.size == temperatures.size) { "Unexpected response from API" }
        val result = mutableMapOf<LocalDateTime, Double>()
        hours.forEachIndexed { i, _ -> result[convertStringToLocalDateTime(hours[i])] = temperatures[i] }
        return result
    }

    private fun extractNext10HourSampleOfPrecipitation(
        hours: List<String>,
        precipitationVolume: List<Double>,
        precipitationProbability: List<Double>,
    ): Map<LocalDateTime, VolumeProbabilityPair> {
        check(hours.size == precipitationVolume.size && hours.size == precipitationProbability.size) { "Unexpected response from API" }
        val result = mutableMapOf<LocalDateTime, VolumeProbabilityPair>()
        hours.forEachIndexed { i, _ ->
            result[convertStringToLocalDateTime(hours[i])] =
                VolumeProbabilityPair(
                    volume = precipitationVolume[i],
                    probability = precipitationProbability[i],
                )
        }
        return result
    }
}
