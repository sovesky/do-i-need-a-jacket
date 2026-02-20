package com.sovesky.doineedajacket.dataproviders.client.dto

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty

@JsonInclude(JsonInclude.Include.NON_NULL)
class Current {
    @get:JsonProperty("time")
    @set:JsonProperty("time")
    @JsonProperty("time")
    var time: String? = null

    @get:JsonProperty("apparent_temperature")
    @set:JsonProperty("apparent_temperature")
    @JsonProperty("apparent_temperature")
    var apparentTemperature: Double? = null

    @get:JsonProperty("precipitation")
    @set:JsonProperty("precipitation")
    @JsonProperty("precipitation")
    var precipitation: Double? = null
}
