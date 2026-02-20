package com.sovesky.doineedajacket.dataproviders.persistence

import com.sovesky.doineedajacket.core.domain.VolumeProbabilityPair
import com.sovesky.doineedajacket.core.domain.Weather
import com.sovesky.doineedajacket.core.usecases.firstTimestamp
import org.junit.jupiter.api.assertNotNull
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.testcontainers.service.connection.ServiceConnection
import org.springframework.test.annotation.Rollback
import org.testcontainers.containers.PostgreSQLContainer
import org.testcontainers.junit.jupiter.Container
import org.testcontainers.junit.jupiter.Testcontainers
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@SpringBootTest
@Testcontainers
class TemperatureLogsRepositoryTest {
    @Autowired
    lateinit var temperatureLogsRepository: TemperatureLogsRepository

    @Test
    fun `dbContainer is running`() {
        assertTrue(postgresContainer.isRunning)
    }

    @Test
    @Rollback // Discard transactional changes after the test
    fun `test insert new temperature log row`() {
        val entity = TemperatureLogs(latitude = 1.0, longitude = 2.0, temperature = mockOpenMeteoDTO())
        val savedEntity = temperatureLogsRepository.save(entity)

        // Verifying the entity was saved
        assertNotNull(savedEntity.id)

        // Optional: Fetch from the database to verify
        val fetchedEntity = temperatureLogsRepository.findById(savedEntity.id!!).orElse(null)
        assertNotNull(fetchedEntity)
        assertEquals(1.0, fetchedEntity.latitude)
        assertEquals(2.0, fetchedEntity.longitude)
        assertNotNull(fetchedEntity.temperature)
    }

    private fun mockOpenMeteoDTO(): Weather =
        Weather(
            currentApparentTemperature = 2.0,
            apparentTemperatureHourly = mapOf(Pair(firstTimestamp, 2.0)),
            timestamp = firstTimestamp,
            precipitationHourly = mapOf(Pair(firstTimestamp, VolumeProbabilityPair(2.0, 0.5))),
        )

    companion object {
        @Container
        @JvmStatic
        @ServiceConnection
        val postgresContainer =
            PostgreSQLContainer<Nothing>("postgres:latest").apply {
                withDatabaseName("doineedajacket")
                withUsername("postgres")
                withPassword("postgres")
            }
    }
}
