package com.sovesky.doineedajacket.dataproviders.client

import com.sovesky.doineedajacket.dataproviders.client.dto.Current
import com.sovesky.doineedajacket.dataproviders.client.dto.Hourly
import com.sovesky.doineedajacket.dataproviders.client.dto.OpenMeteoDTO
import org.slf4j.LoggerFactory
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Component
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import kotlin.random.Random

@Component
@Profile("load")
class GetWeatherFromFake : BaseWeatherAPI {
    private val logger = LoggerFactory.getLogger(javaClass)

    override fun get(
        latitude: Double,
        longitude: Double,
        daily: String,
        hourly: String,
        current: String,
        timezone: String,
        forecastDays: Int,
    ): OpenMeteoDTO {
        logger.debug("REQUEST TO FAKE API")

        val current = Current()

        current.time = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        current.apparentTemperature = Random.nextDouble()
        current.precipitation = Random.nextDouble()

        val hourly = Hourly()
        hourly.time =
            listOf(
                LocalDateTime.now().plus(1, ChronoUnit.HOURS).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
                LocalDateTime.now().plus(2, ChronoUnit.HOURS).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
            )
        hourly.apparentTemperature =
            listOf(
                Random.nextDouble(),
                Random.nextDouble(),
            )
        hourly.precipitation =
            listOf(
                Random.nextDouble(),
                Random.nextDouble(),
            )
        hourly.precipitationProbability =
            listOf(
                Random.nextDouble(),
                Random.nextDouble(),
            )

        Thread.sleep(Random.nextLong(5000))

        return OpenMeteoDTO().apply {
            this.current = current
            this.hourly = hourly
        }
    }
}
