package com.sovesky.doineedajacket.dataproviders.client.dto

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.databind.ObjectMapper

@JsonInclude(JsonInclude.Include.NON_NULL)
class OpenMeteoDTO {
    @get:JsonProperty("current")
    @set:JsonProperty("current")
    @JsonProperty("current")
    var current: Current = Current()

    @get:JsonProperty("hourly")
    @set:JsonProperty("hourly")
    @JsonProperty("hourly")
    var hourly: Hourly = Hourly()

    override fun toString(): String = ObjectMapper().writeValueAsString(this)
}
