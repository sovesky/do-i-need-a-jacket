package com.sovesky.doineedajacket.dataproviders.client

import com.sovesky.doineedajacket.dataproviders.client.dto.OpenMeteoDTO
import org.springframework.stereotype.Component

@Component
interface BaseWeatherAPI {
    fun get(
        latitude: Double,
        longitude: Double,
        daily: String = "apparent_temperature_min",
        hourly: String = "apparent_temperature",
        current: String = "apparent_temperature",
        timezone: String = "auto",
        forecastDays: Int = 1,
    ): OpenMeteoDTO
}
