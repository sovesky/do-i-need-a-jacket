package com.sovesky.doineedajacket.dataproviders.client

import com.sovesky.doineedajacket.dataproviders.client.dto.OpenMeteoDTO
import org.springframework.cloud.openfeign.FeignClient
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Component
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam

@FeignClient(name = "getWeatherByCoordinates")
@Profile("!load")
@Component
interface GetWeatherFromOpenMeteo : BaseWeatherAPI {
    @GetMapping()
    override fun get(
        @RequestParam("latitude") latitude: Double,
        @RequestParam("longitude") longitude: Double,
        @RequestParam("daily") daily: String,
        @RequestParam("hourly") hourly: String,
        @RequestParam("current") current: String,
        @RequestParam("timezone") timezone: String,
        @RequestParam("forecast_days") forecastDays: Int,
    ): OpenMeteoDTO
}
