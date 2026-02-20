package com.sovesky.doineedajacket.dataproviders.client.dto

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty

@JsonInclude(JsonInclude.Include.NON_NULL)
class Hourly {
    @get:JsonProperty("time")
    @set:JsonProperty("time")
    @JsonProperty("time")
    var time: List<String> = emptyList()

    @get:JsonProperty("apparent_temperature")
    @set:JsonProperty("apparent_temperature")
    @JsonProperty("apparent_temperature")
    var apparentTemperature: List<Double> = emptyList()

    @get:JsonProperty("precipitation")
    @set:JsonProperty("precipitation")
    @JsonProperty("precipitation")
    var precipitation: List<Double> = emptyList()

    @get:JsonProperty("precipitation_probability")
    @set:JsonProperty("precipitation_probability")
    @JsonProperty("precipitation_probability")
    var precipitationProbability: List<Double> = emptyList()
}
