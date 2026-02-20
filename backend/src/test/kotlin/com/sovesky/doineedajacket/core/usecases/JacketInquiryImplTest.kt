package com.sovesky.doineedajacket.core.usecases

import com.sovesky.doineedajacket.configs.DoINeedAJacketProperties
import com.sovesky.doineedajacket.core.dataproviders.GetWeatherApi
import com.sovesky.doineedajacket.core.domain.VolumeProbabilityPair
import com.sovesky.doineedajacket.dataproviders.persistence.TemperatureLogs
import com.sovesky.doineedajacket.fakes.FakeTemperatureLogsRepository
import io.mockk.Called
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestInstance
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.ValueSource
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit
import java.util.stream.Stream

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class JacketInquiryImplTest {
    lateinit var jacketInquiry: JacketInquiry
    lateinit var weatherApi: GetWeatherApi
    lateinit var temperatureLogsRepository: FakeTemperatureLogsRepository

    @BeforeEach
    internal fun beforeEach() {
        weatherApi = mockk<GetWeatherApi>()
        temperatureLogsRepository = FakeTemperatureLogsRepository()
        jacketInquiry = JacketInquiryImpl(weatherApi, temperatureLogsRepository, DoINeedAJacketProperties(3, 20.0))
    }

    @Test
    fun whenApiFails_thenThrowsException() {
        // given
        every { weatherApi.getByPoint(any()) }.throws(Exception())
        // when then
        assertThrows<Exception> { jacketInquiry.doJacketInquiry(1.0, 2.0) }
    }

    @ParameterizedTest
    @ValueSource(doubles = [0.0, -1.0, Double.MIN_VALUE, 18.0, 19.99999])
    fun `when is currently cold, jacket inquiry is true`(currentColdTemperature: Double) {
        // given
        every { weatherApi.getByPoint(any()) } returns mockWarmAndDryWeatherResponse(overriddenCurrentTemperature = currentColdTemperature)

        // when
        val result = jacketInquiry.doJacketInquiry(1.0, 1.0)

        // then
        assertThat(result.response).isTrue
    }

    @Test
    fun `when it will be cold, jacket inquiry is true`() {
        // given
        val hourlyColdTemperatures = listOf(0.0, -1.0, Double.MIN_VALUE, 18.0, 19.99999)
        every { weatherApi.getByPoint(any()) } returns mockWarmAndDryWeatherResponse(overriddenHourlyTemperatures = hourlyColdTemperatures)

        // when
        val result = jacketInquiry.doJacketInquiry(1.0, 1.0)

        // then
        assertThat(result.response).isTrue
    }

    @Test
    fun `when at least 1h of cold, jacket inquiry is true`() {
        // given
        val hourlyMixedTemperatures = listOf(20.0, 22.0, Double.MAX_VALUE, 21.000009, 19.0)
        every { weatherApi.getByPoint(any()) } returns mockWarmAndDryWeatherResponse(overriddenHourlyTemperatures = hourlyMixedTemperatures)

        // when
        val result = jacketInquiry.doJacketInquiry(1.0, 1.0)

        // then
        assertThat(result.response).isTrue
    }

    @Test
    fun `when current temp cold but hourly is warm, jacket inquiry is true`() {
        // given
        val hourlyMixedTemperatures = listOf(20.0, 22.0, Double.MAX_VALUE, 21.000009)
        every {
            weatherApi.getByPoint(
                any(),
            )
        } returns mockWarmAndDryWeatherResponse(overriddenCurrentTemperature = 19.0, overriddenHourlyTemperatures = hourlyMixedTemperatures)

        // when
        val result = jacketInquiry.doJacketInquiry(1.0, 1.0)

        // then
        assertThat(result.response).isTrue
    }

    @ParameterizedTest
    @ValueSource(doubles = [20.0, 21.99999, Double.MAX_VALUE])
    fun `when is currently warm, jacket inquiry is false`(currentWarmTemperature: Double) {
        // given
        every { weatherApi.getByPoint(any()) } returns mockWarmAndDryWeatherResponse(overriddenCurrentTemperature = currentWarmTemperature)

        // when
        val result = jacketInquiry.doJacketInquiry(1.0, 1.0)

        // then
        assertThat(result.response).isFalse
    }

    @Test
    fun `when it will be warm, jacket inquiry is false`() {
        // given
        val hourlyWarmTemperatures = listOf(20.0, 22.0, Double.MAX_VALUE, 21.000009)
        every { weatherApi.getByPoint(any()) } returns mockWarmAndDryWeatherResponse(overriddenHourlyTemperatures = hourlyWarmTemperatures)

        // when
        val result = jacketInquiry.doJacketInquiry(1.0, 1.0)

        // then
        assertThat(result.response).isFalse
    }

    @Test
    fun `when it rains, jacket inquiry is true`() {
        // given
        val hourlyRainy =
            listOf(
                VolumeProbabilityPair(4.0, 1.0),
                VolumeProbabilityPair(1.0, 0.4),
                VolumeProbabilityPair(1.000001, 0.300001),
            )
        every { weatherApi.getByPoint(any()) } returns mockWarmAndDryWeatherResponse(overriddenHourlyPrecipitation = hourlyRainy)

        // when
        val result = jacketInquiry.doJacketInquiry(1.0, 1.0)

        // then
        assertThat(result.response).isTrue
    }

    @Test
    fun `when cache hit, then API call is not done`() {
        // given
        val hourlyTemperatures = listOf(20.0, 22.0, Double.MAX_VALUE, 21.000009)
        val cachedWeather =
            mockWarmAndDryWeatherResponse(overriddenCurrentTemperature = 19.0, overriddenHourlyTemperatures = hourlyTemperatures)
        temperatureLogsRepository.save(
            TemperatureLogs(longitude = 1.0, latitude = 1.0, temperature = cachedWeather, createdAt = LocalDateTime.now()),
        )

        // when
        jacketInquiry.doJacketInquiry(1.0, 1.0)

        // then
        verify { weatherApi wasNot Called }
    }

    @Test
    fun `when cache miss, then API call is done and DB save is done`() {
        // given
        val hourlyTemperatures = listOf(20.0, 22.0, Double.MAX_VALUE, 21.000009)
        val cachedWeather =
            mockWarmAndDryWeatherResponse(overriddenCurrentTemperature = 19.0, overriddenHourlyTemperatures = hourlyTemperatures)
        // old entry in cache
        temperatureLogsRepository.save(
            TemperatureLogs(
                longitude = 1.0,
                latitude = 1.0,
                temperature = cachedWeather,
                createdAt =
                    LocalDateTime.now().minus(
                        1,
                        ChronoUnit.DAYS,
                    ),
            ),
        )
        // mocking api response
        every {
            weatherApi.getByPoint(
                any(),
            )
        } returns mockWarmAndDryWeatherResponse(overriddenCurrentTemperature = 19.0, overriddenHourlyTemperatures = hourlyTemperatures)

        // when
        jacketInquiry.doJacketInquiry(1.0, 1.0)

        // then
        verify(exactly = 1) { weatherApi.getByPoint(any()) }
        assertThat(temperatureLogsRepository.countFindCalls).isOne
        assertThat(temperatureLogsRepository.countSaveCalls).isEqualTo(2)
    }

    companion object {
        fun provideHighPrecipitationInput(): Stream<Arguments> =
            Stream.of(
                Arguments.of(4.0, 1),
                Arguments.of(1, 0.4),
                Arguments.of(1.000001, 0.300001),
            )
    }
}
