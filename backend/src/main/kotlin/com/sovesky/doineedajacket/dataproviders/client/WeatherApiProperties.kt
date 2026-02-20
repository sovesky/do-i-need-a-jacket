package com.sovesky.doineedajacket.dataproviders.client

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.context.annotation.Configuration

@Configuration
@ConfigurationProperties(prefix = "weather-api")
class WeatherApiProperties {
    private val url: String? = null
}
