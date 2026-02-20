package com.sovesky.doineedajacket.configs

import com.sovesky.doineedajacket.core.dataproviders.GetWeatherApi
import com.sovesky.doineedajacket.core.usecases.JacketInquiry
import com.sovesky.doineedajacket.core.usecases.JacketInquiryImpl
import com.sovesky.doineedajacket.dataproviders.persistence.TemperatureLogsRepository
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
@EnableConfigurationProperties(DoINeedAJacketProperties::class)
class JacketInquiryConfig {
    @Bean
    fun jacketInquiry(
        getWeather: GetWeatherApi,
        temperatureLogsRepository: TemperatureLogsRepository,
        doINeedAJacketProperties: DoINeedAJacketProperties,
    ): JacketInquiry = JacketInquiryImpl(getWeather, temperatureLogsRepository, doINeedAJacketProperties)
}

@ConfigurationProperties(prefix = "doineedajacket")
data class DoINeedAJacketProperties(
    var geolocationPrecision: Int = 3,
    var tempThreshold: Double = 20.0,
)
