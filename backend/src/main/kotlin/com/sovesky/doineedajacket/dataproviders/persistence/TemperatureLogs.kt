package com.sovesky.doineedajacket.dataproviders.persistence

import com.sovesky.doineedajacket.core.domain.Weather
import org.springframework.data.annotation.Id
import org.springframework.data.geo.Point
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Table
import java.time.LocalDateTime
import java.util.UUID

@Table("temperature_logs")
data class TemperatureLogs(
    @Id @Column("id") val id: UUID? = null,
    @Column("longitude") val longitude: Double?,
    @Column("latitude") val latitude: Double?,
    @Column("temperature") val temperature: Weather?,
    @Column("created_at") val createdAt: LocalDateTime = LocalDateTime.now(),
) {
    companion object {
        fun from(
            point: Point,
            weather: Weather,
        ): TemperatureLogs = TemperatureLogs(longitude = point.x, latitude = point.y, temperature = weather)
    }
}
