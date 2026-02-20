package com.sovesky.doineedajacket.dataproviders.persistence

import org.springframework.data.jdbc.repository.query.Query
import org.springframework.data.repository.CrudRepository
import org.springframework.data.repository.query.Param
import java.time.LocalDateTime
import java.util.UUID

interface TemperatureLogsRepository : CrudRepository<TemperatureLogs, UUID> {
    @Query(
        "select latitude, longitude, temperature, created_at from temperature_logs where latitude = :latitude and longitude = :longitude and created_at <= :created_at + INTERVAL '1 hour'",
    )
    fun findByCoordinatesAndTime(
        @Param("longitude") longitude: Double,
        @Param("latitude") latitude: Double,
        @Param("created_at") timestamp: LocalDateTime,
    ): TemperatureLogs?
}
