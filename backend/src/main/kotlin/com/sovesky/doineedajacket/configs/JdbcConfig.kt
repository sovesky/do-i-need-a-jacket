package com.sovesky.doineedajacket.configs

import com.fasterxml.jackson.databind.ObjectMapper
import com.sovesky.doineedajacket.core.domain.Weather
import org.postgresql.util.PGobject
import org.springframework.context.annotation.Configuration
import org.springframework.core.convert.converter.Converter
import org.springframework.data.convert.ReadingConverter
import org.springframework.data.convert.WritingConverter
import org.springframework.data.jdbc.repository.config.AbstractJdbcConfiguration
import org.springframework.stereotype.Component

/**
 * Configuration to register custom writing/reading converters to/from JSONB column
 */
@Configuration
class JdbcConfig(
    private val temperatureReadingConverter: TemperatureReadingConverter,
    private val temperatureWritingConverter: TemperatureWritingConverter,
) : AbstractJdbcConfiguration() {
    override fun userConverters(): MutableList<*> =
        mutableListOf(
            temperatureReadingConverter,
            temperatureWritingConverter,
        )
}

@Component
@ReadingConverter
class TemperatureReadingConverter(
    private val objectMapper: ObjectMapper,
) : Converter<PGobject, Weather> {
    override fun convert(pgObject: PGobject): Weather {
        val source = pgObject.value
        return objectMapper.readValue(source, Weather::class.java)
    }
}

@Component
@WritingConverter
class TemperatureWritingConverter(
    private val objectMapper: ObjectMapper,
) : Converter<Weather, PGobject> {
    override fun convert(source: Weather): PGobject {
        val jsonObject = PGobject()
        jsonObject.type = "jsonb"
        jsonObject.value = objectMapper.writeValueAsString(source)
        return jsonObject
    }
}
