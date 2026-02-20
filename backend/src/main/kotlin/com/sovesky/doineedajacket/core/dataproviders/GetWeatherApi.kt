package com.sovesky.doineedajacket.core.dataproviders

import com.sovesky.doineedajacket.core.domain.Weather
import org.springframework.data.geo.Point

interface GetWeatherApi {
    fun getByPoint(point: Point): Weather
}
