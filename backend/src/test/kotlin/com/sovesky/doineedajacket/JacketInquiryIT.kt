package com.sovesky.doineedajacket

import com.ninjasquad.springmockk.MockkBean
import com.sovesky.doineedajacket.core.dataproviders.GetWeatherApi
import com.sovesky.doineedajacket.core.domain.JacketInquiryResponse
import com.sovesky.doineedajacket.core.usecases.JacketInquiry
import com.sovesky.doineedajacket.core.usecases.mockWarmAndDryWeatherResponse
import com.sovesky.doineedajacket.dataproviders.persistence.TemperatureLogsRepository
import io.mockk.every
import org.assertj.core.api.Assertions.assertThat
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.web.server.LocalServerPort
import org.springframework.boot.testcontainers.service.connection.ServiceConnection
import org.springframework.data.geo.Point
import org.springframework.test.annotation.Rollback
import org.springframework.test.context.aot.DisabledInAotMode
import org.springframework.test.web.reactive.server.WebTestClient
import org.springframework.test.web.reactive.server.expectBody
import org.testcontainers.containers.PostgreSQLContainer
import org.testcontainers.junit.jupiter.Container
import org.testcontainers.junit.jupiter.Testcontainers
import kotlin.test.Test

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
@DisabledInAotMode
class JacketInquiryIT {
    @Autowired
    lateinit var jacketInquiry: JacketInquiry

    @Autowired
    lateinit var temperatureLogsRepository: TemperatureLogsRepository

    @MockkBean
    lateinit var getWeatherApi: GetWeatherApi

    @LocalServerPort
    var port: Int = 0

    @Autowired
    lateinit var webClient: WebTestClient

    @Test
    @Rollback
    fun `when first request fetch data from API and persist in DB`() {
        // given
        val coordinates = Point(1.0, 1.0)
        every {
            getWeatherApi.getByPoint(any())
        } returns mockWarmAndDryWeatherResponse()

        // when
        val result =
            webClient
                .get()
                .uri("/doineedajacket?x=${coordinates.x}&y=${coordinates.y}")
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody<JacketInquiryResponse>()
                .returnResult()

        // then
        val countPersistedRow = temperatureLogsRepository.findAll().count()
        assertThat(countPersistedRow).isOne
        assertThat(result.responseBody).isNotNull
    }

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
