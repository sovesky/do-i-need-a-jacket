package com.sovesky.doineedajacket.fakes

import com.sovesky.doineedajacket.dataproviders.persistence.TemperatureLogs
import com.sovesky.doineedajacket.dataproviders.persistence.TemperatureLogsRepository
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit
import java.util.Optional
import java.util.UUID

class FakeTemperatureLogsRepository : TemperatureLogsRepository {
    private val temperatureLogsStore = mutableListOf<TemperatureLogs>()
    var countSaveCalls: Int = 0
    var countFindCalls: Int = 0

    override fun findByCoordinatesAndTime(
        longitude: Double,
        latitude: Double,
        timestamp: LocalDateTime,
    ): TemperatureLogs? {
        val result =
            temperatureLogsStore.find {
                it.latitude == latitude &&
                    it.longitude == longitude &&
                    it.createdAt.until(timestamp, ChronoUnit.HOURS) <= 1
            }
        countFindCalls++
        return result
    }

    override fun <S : TemperatureLogs?> save(entity: S & Any): S & Any {
        temperatureLogsStore.add(entity)
        countSaveCalls++
        return entity
    }

    override fun <S : TemperatureLogs?> saveAll(entities: Iterable<S?>): Iterable<S?> {
        TODO("Not yet implemented")
    }

    override fun findById(id: UUID): Optional<TemperatureLogs?> {
        TODO("Not yet implemented")
    }

    override fun existsById(id: UUID): Boolean {
        TODO("Not yet implemented")
    }

    override fun findAll(): Iterable<TemperatureLogs?> {
        TODO("Not yet implemented")
    }

    override fun findAllById(ids: Iterable<UUID?>): Iterable<TemperatureLogs?> {
        TODO("Not yet implemented")
    }

    override fun count(): Long {
        TODO("Not yet implemented")
    }

    override fun deleteById(id: UUID) {
        TODO("Not yet implemented")
    }

    override fun delete(entity: TemperatureLogs) {
        TODO("Not yet implemented")
    }

    override fun deleteAllById(ids: Iterable<UUID?>) {
        TODO("Not yet implemented")
    }

    override fun deleteAll(entities: Iterable<TemperatureLogs?>) {
        TODO("Not yet implemented")
    }

    override fun deleteAll() {
        TODO("Not yet implemented")
    }
}
